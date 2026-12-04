/*
 * sign.sproof.com API Documentation
 * **Secure digital signatures made easy.** Developed by **sproof** in Salzburg, Austria, this API allows you to integrate legally binding signature workflows directly into your application.   Learn more about our mission at [sproof.com](https://sproof.com).  ### 🎓 sproof Academy Accelerate your integration with our [Academy modules](https://sproof.atlassian.net/wiki/spaces/Academy/pages/1178664961/sproof+Sign+Quick+Start+Guide+API). These guides cover essential use cases and implementation steps:  * **[Collecting Signatures](https://sproof.atlassian.net/wiki/spaces/Academy/pages/1178107908/sproof+Sign+Collecting+Signatures+API):** Learn how to send documents, handle real-time status updates via callbacks, and retrieve final signed files. * **[Signature Workflows](https://sproof.atlassian.net/wiki/spaces/Academy/pages/1178075162/sproof+Sign+Collecting+Signatures+incl.+Workflow+API):** Streamline processes by merging dynamic documents with pre-configured workflows. Covers workflow creation, recipient invitations, and automated tracking. * **[Embedded Signing Widget](https://sproof.atlassian.net/wiki/spaces/Academy/pages/1178697759/sproof+Widget+Embed+Signing+API):** Integrate the signing experience directly into your own website or application for a seamless user journey.  ### 🔗 Quick Links * **Base URL:** `https://sign.sproof.com/api/v1/` * **Web App:** [sign.sproof.com](https://sign.sproof.com/) * **Developer Support:** [Join our Discord Server](https://discord.gg/HjWe6MUMJ4)   # Using the member ID The member ID can be used to open the document directly within the sproof sign editor after creating a [signature request](#operation/createSignatureRequest). It can be found in the response object after a successful call.  To open the editor the member ID has to be appended to the URL as follows: `https://sign.sproof.com/#/editor/{memberId}`   ### Javascript code sample:  ``` const requestBody = {     \"token\": \"XXXXXXXX-XXXX-XXXX-XXXXXXXXXXXX\",     \"data\": base64File,     \"callbackUrl\": \"https://webhook.site/abc\",     \"fileName\": \"important_contract\",     \"email\": \"max.mustermann@sproof.com\",     \"firstName\": \"Max\",     \"lastName\": \"Mustermann\", }; const requestOptions = {     'method': 'post',     'headers': { 'Content-Type': 'application/json' },     'body': JSON.stringify(requestBody), }; const response = await fetch(\"https://sign.sproof.com/api/v1/documents\", requestOptions); const responseJson = await response.json();  //open the document in the sproof sign editor window.open(\"https://sign.sproof.com/#/editor/\" + responseJson.member.id); ```    # Embed sproof sign in an iframe **Warning! This only works for qualified electronic signatures, as they provide a second factor for authentication!** The [Create signature request](#operation/createSignatureRequest) call can be used to create a signature request. By default, the sproof sign backend sends out emails to all signers.     - For this use case we set the `doNotSendEmail` property in the signer object of the  request to `true`, to avoid sending extra emails to the signer.   - set the `signatureTypes` to `qualified`, i.e. requires a signature with qualified electronic signature.   - Parse the returned JSON object to get the ID of the created document for the respective signer.   - Display an iframe and set the URL to https://sign.sproof.com/#/editor/{ID}   - Optionally set the parameters `returnUrl` and `returnBtnText` to direct the signer to the next document after signing or to return them to a custom page of your application (see image below)  <img style=\"max-width: 650px; width: 100%; display: block; margin: 2.5rem auto;\" class=\"docImg\" src=\"../img/return_btn_text_iframe.png\" />  # Text Placeholders Overview Text placeholders are used in documents (e.g., Microsoft Word DOCX, Google Docs, PDF) to define signature positions or form fields. These placeholders are recognized and processed during the upload.  ## Key Features - **Customizable Appearance:** You can change the color of text placeholders to make them invisible within the document. - **Size Adjustment:** Prefixing a text placeholder with underscores `_` allows you to adjust its size.  ## Constraints - **Minimum Font Size:** Text placeholders must have a font size of at least 4pt to be recognized. - **Single Line Requirement:** Placeholders must not contain line breaks.  ## Signature Placeholders Signature placeholders specify where a document should be signed by designated individuals. The format for a signature placeholder is as follows:  ``` {sproof{first_name, last_name, email_address, signing_order, [optional] doNotSendEmail}sproof} ```  ### Field Descriptions 1. **first_name**:    - **Description**: The first name of the recipient.   - **Example**: `John`   - **Required**: Yes  2. **last_name**:    - **Description**: The last name of the recipient.   - **Example**: `Doe`   - **Required**: Yes  3. **email_address**:    - **Description**: The email address of the recipient. This address will be used to invite the person to sign the document.   - **Example**: `john.doe@example.com`   - **Required**: Yes  4. **signing_order**:    - **Description**: Specifies the order in which the recipients will sign the document. Recipients with the same order value will be invited to sign simultaneously. If you want the document to be signed sequentially, assign incremental values (e.g., `1`, `2`, `3`, etc.).   - **Example**: `1`   - **Required**: Yes  5. **doNotSendEmail** (Optional):    - **Description**: A flag that indicates whether the recipient should receive an email invitation to sign the document. If set to `true`, the signatory will not receive an email.   - **Example**: `true`   - **Default Value**: `false`   - **Required**: No  ### Example ``` {sproof{John, Doe, john.doe@example.com, 1, true}sproof} ```  ### Usage **To activate signature placeholders, set the `usePlaceholders` flag to `true` in the [Create Signature Request](#operation/createSignatureRequest) API call.**  When a document containing signature placeholders is opened in the sproof sign interface, a dialog opens showing the specified recipients. Recipients can then be invited to the document with one click or edited further in the editor. The `signing_order` parameter controls whether all signatories are invited simultaneously or sequentially.  ![Signature Placeholder Example](../img/placeholder_popup.png)  ## Form Field Placeholders Form field placeholders define where users can enter information such as text, dates, or checkboxes. The format for a form field placeholder is as follows:  ``` {sp{type, [optional] label, [optional] content, [optional] recipient_email, [optional] required}sp} ```  ### Field Descriptions 1. **type**:    - **Description**: Specifies the type of form field to be created.   - **Available Options**:     - `TB` - TextBox     - `IB` - IBAN Field     - `DB` - Date Box     - `CB` - Checkbox - **The checkbox requires only a single underscore (_) and its size depends on the font size of the underscore**   - **Example**: `TB`   - **Required**: Yes  2. **label** (Optional):    - **Description**: Defines the label that will be displayed for the form field. This provides a visual cue to the user about what information is expected.   - **Example**: `Name`   - **Required**: No  3. **content** (Optional):    - **Description**: Prefills the form field with the specified content. This is useful for providing default values or examples.   - **Example**: `John Doe`   - **Required**: No  4. **recipient_email** (Optional):    - **Description**: The email address of the recipient assigned to the form field. If not provided, the field is unassigned and can be filled out by anyone with access to the document.   - **Example**: `john.doe@example.com`   - **Required**: No  5. **required** (Optional):    - **Description**: Indicates whether the form field is mandatory for the user to fill out. If set to `true`, the form cannot be submitted until the field is completed.   - **Example**: `true`   - **Default Value**: `false`   - **Required**: No  ### Example ``` {sp{TB, Name, John Doe, john.doe@example.com, true}sp} ``` ### Usage To include form field placeholders, simply insert them into your document and configure the fields as required.  ## Example Files Download example files to see how placeholders are implemented in practice: - [Signature Placeholder Example File (German)](files/Platzhalter-Demo.docx) - [Signature Placeholder Example File (English)](files/Placeholder-Demo.docx) - [Formfield Example File (English)](files/FormField-Demo.docx)  # Authentication  sproof sign uses an **api key** for authentication. It can be obtained by purchasing an enterprise plan. The key can be found in the settings page of the administrator profile (see image below).  <img style=\"max-width: 650px; width: 100%; display: block; margin: 2.5rem auto;\" class=\"docImg\" src=\"../img/api_keys_dashboard.png\" />  # Changelog ## 17/03/2026 - version 3.0.2  - **Updated**: Improved `POST /folder/{folderId}/documents` description and `DELETE /documents/{memberId}` behavior for single documents and documents in an envelope (sender/recipient handling and the `all` parameter).   **[View Full Changelog](https://sign.sproof.com/api/v1/changelog)** 
 *
 * OpenAPI spec version: 3.0.2
 * Contact: support@sproof.com
 *
 * NOTE: This class is auto generated by the swagger code generator program.
 * https://github.com/swagger-api/swagger-codegen.git
 * Do not edit the class manually.
 */

package com.sproof.sign.api.v1.client;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.sproof.sign.api.v1.client.DocumentResponseBox;
import com.sproof.sign.api.v1.client.SproofMember;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
/**
 * SproofDocument
 */

@jakarta.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaClientCodegen", date = "2026-04-02T16:50:48.116011200+02:00[Europe/Vienna]")

public class SproofDocument {
  @JsonProperty("name")
  private String name = null;

  @JsonProperty("id")
  private String id = null;

  @JsonProperty("updatedAt")
  private LocalDate updatedAt = null;

  @JsonProperty("createdAt")
  private LocalDate createdAt = null;

  @JsonProperty("signaturesTypes")
  private List<String> signaturesTypes = null;

  @JsonProperty("callbackUrl")
  private String callbackUrl = null;

  @JsonProperty("returnUrl")
  private String returnUrl = null;

  @JsonProperty("returnBtnText")
  private String returnBtnText = null;

  @JsonProperty("inPersonSigning")
  private Boolean inPersonSigning = null;

  @JsonProperty("signingRound")
  private BigDecimal signingRound = null;

  @JsonProperty("state")
  private String state = null;

  @JsonProperty("member")
  private AllOfSproofDocumentMember member = null;

  @JsonProperty("members")
  private List<SproofMember> members = null;

  @JsonProperty("boxes")
  private List<DocumentResponseBox> boxes = null;

  @JsonProperty("refId")
  private String refId = null;

  @JsonProperty("allSignersSigned")
  private Boolean allSignersSigned = null;

  @JsonProperty("allMembersSigned")
  private Boolean allMembersSigned = null;

  @JsonProperty("focusedSigningMode")
  private Boolean focusedSigningMode = null;

  public SproofDocument name(String name) {
    this.name = name;
    return this;
  }

   /**
   * Document name
   * @return name
  **/
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public SproofDocument id(String id) {
    this.id = id;
    return this;
  }

   /**
   * Document ID
   * @return id
  **/
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public SproofDocument updatedAt(LocalDate updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

   /**
   * Date of last document update
   * @return updatedAt
  **/
  public LocalDate getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDate updatedAt) {
    this.updatedAt = updatedAt;
  }

  public SproofDocument createdAt(LocalDate createdAt) {
    this.createdAt = createdAt;
    return this;
  }

   /**
   * Creation date of document
   * @return createdAt
  **/
  public LocalDate getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDate createdAt) {
    this.createdAt = createdAt;
  }

  public SproofDocument signaturesTypes(List<String> signaturesTypes) {
    this.signaturesTypes = signaturesTypes;
    return this;
  }

  public SproofDocument addSignaturesTypesItem(String signaturesTypesItem) {
    if (this.signaturesTypes == null) {
      this.signaturesTypes = new ArrayList<>();
    }
    this.signaturesTypes.add(signaturesTypesItem);
    return this;
  }

   /**
   * The types of signatures that are allowed for this recipient, can be overwritten by recipient signature types. Options: [&#x27;advanced&#x27;, &#x27;advancedPlus&#x27;, &#x27;qualified&#x27;, &#x27;simple&#x27;,&#x27;qualifiedPlusIdent&#x27;]
   * @return signaturesTypes
  **/
  public List<String> getSignaturesTypes() {
    return signaturesTypes;
  }

  public void setSignaturesTypes(List<String> signaturesTypes) {
    this.signaturesTypes = signaturesTypes;
  }

  public SproofDocument callbackUrl(String callbackUrl) {
    this.callbackUrl = callbackUrl;
    return this;
  }

   /**
   * A post request including the document will be sent to this Url when a new signature is created
   * @return callbackUrl
  **/
  public String getCallbackUrl() {
    return callbackUrl;
  }

  public void setCallbackUrl(String callbackUrl) {
    this.callbackUrl = callbackUrl;
  }

  public SproofDocument returnUrl(String returnUrl) {
    this.returnUrl = returnUrl;
    return this;
  }

   /**
   * The link of the return button after signing a document
   * @return returnUrl
  **/
  public String getReturnUrl() {
    return returnUrl;
  }

  public void setReturnUrl(String returnUrl) {
    this.returnUrl = returnUrl;
  }

  public SproofDocument returnBtnText(String returnBtnText) {
    this.returnBtnText = returnBtnText;
    return this;
  }

   /**
   * The text of the return button after signing a document
   * @return returnBtnText
  **/
  public String getReturnBtnText() {
    return returnBtnText;
  }

  public void setReturnBtnText(String returnBtnText) {
    this.returnBtnText = returnBtnText;
  }

  public SproofDocument inPersonSigning(Boolean inPersonSigning) {
    this.inPersonSigning = inPersonSigning;
    return this;
  }

   /**
   * Get inPersonSigning
   * @return inPersonSigning
  **/
  public Boolean isInPersonSigning() {
    return inPersonSigning;
  }

  public void setInPersonSigning(Boolean inPersonSigning) {
    this.inPersonSigning = inPersonSigning;
  }

  public SproofDocument signingRound(BigDecimal signingRound) {
    this.signingRound = signingRound;
    return this;
  }

   /**
   * Get signingRound
   * @return signingRound
  **/
  public BigDecimal getSigningRound() {
    return signingRound;
  }

  public void setSigningRound(BigDecimal signingRound) {
    this.signingRound = signingRound;
  }

  public SproofDocument state(String state) {
    this.state = state;
    return this;
  }

   /**
   * The current state of the document. Possible values are: draft, pending, declined, completed, attachment, manuallyPending, manuallyCompleted
   * @return state
  **/
  public String getState() {
    return state;
  }

  public void setState(String state) {
    this.state = state;
  }

  public SproofDocument member(AllOfSproofDocumentMember member) {
    this.member = member;
    return this;
  }

   /**
   * Get member
   * @return member
  **/
  public AllOfSproofDocumentMember getMember() {
    return member;
  }

  public void setMember(AllOfSproofDocumentMember member) {
    this.member = member;
  }

  public SproofDocument members(List<SproofMember> members) {
    this.members = members;
    return this;
  }

  public SproofDocument addMembersItem(SproofMember membersItem) {
    if (this.members == null) {
      this.members = new ArrayList<>();
    }
    this.members.add(membersItem);
    return this;
  }

   /**
   * A list of invited contacts
   * @return members
  **/
  public List<SproofMember> getMembers() {
    return members;
  }

  public void setMembers(List<SproofMember> members) {
    this.members = members;
  }

  public SproofDocument boxes(List<DocumentResponseBox> boxes) {
    this.boxes = boxes;
    return this;
  }

  public SproofDocument addBoxesItem(DocumentResponseBox boxesItem) {
    if (this.boxes == null) {
      this.boxes = new ArrayList<>();
    }
    this.boxes.add(boxesItem);
    return this;
  }

   /**
   * Signature position data with additional response-specific fields. The cardStyle, pageWidth, and pageHeight fields are optional and may not be present in all API responses.
   * @return boxes
  **/
  public List<DocumentResponseBox> getBoxes() {
    return boxes;
  }

  public void setBoxes(List<DocumentResponseBox> boxes) {
    this.boxes = boxes;
  }

  public SproofDocument refId(String refId) {
    this.refId = refId;
    return this;
  }

   /**
   * Get refId
   * @return refId
  **/
  public String getRefId() {
    return refId;
  }

  public void setRefId(String refId) {
    this.refId = refId;
  }

  public SproofDocument allSignersSigned(Boolean allSignersSigned) {
    this.allSignersSigned = allSignersSigned;
    return this;
  }

   /**
   * Get allSignersSigned
   * @return allSignersSigned
  **/
  public Boolean isAllSignersSigned() {
    return allSignersSigned;
  }

  public void setAllSignersSigned(Boolean allSignersSigned) {
    this.allSignersSigned = allSignersSigned;
  }

  public SproofDocument allMembersSigned(Boolean allMembersSigned) {
    this.allMembersSigned = allMembersSigned;
    return this;
  }

   /**
   * Get allMembersSigned
   * @return allMembersSigned
  **/
  public Boolean isAllMembersSigned() {
    return allMembersSigned;
  }

  public void setAllMembersSigned(Boolean allMembersSigned) {
    this.allMembersSigned = allMembersSigned;
  }

  public SproofDocument focusedSigningMode(Boolean focusedSigningMode) {
    this.focusedSigningMode = focusedSigningMode;
    return this;
  }

   /**
   * Get focusedSigningMode
   * @return focusedSigningMode
  **/
  public Boolean isFocusedSigningMode() {
    return focusedSigningMode;
  }

  public void setFocusedSigningMode(Boolean focusedSigningMode) {
    this.focusedSigningMode = focusedSigningMode;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SproofDocument sproofDocument = (SproofDocument) o;
    return Objects.equals(this.name, sproofDocument.name) &&
        Objects.equals(this.id, sproofDocument.id) &&
        Objects.equals(this.updatedAt, sproofDocument.updatedAt) &&
        Objects.equals(this.createdAt, sproofDocument.createdAt) &&
        Objects.equals(this.signaturesTypes, sproofDocument.signaturesTypes) &&
        Objects.equals(this.callbackUrl, sproofDocument.callbackUrl) &&
        Objects.equals(this.returnUrl, sproofDocument.returnUrl) &&
        Objects.equals(this.returnBtnText, sproofDocument.returnBtnText) &&
        Objects.equals(this.inPersonSigning, sproofDocument.inPersonSigning) &&
        Objects.equals(this.signingRound, sproofDocument.signingRound) &&
        Objects.equals(this.state, sproofDocument.state) &&
        Objects.equals(this.member, sproofDocument.member) &&
        Objects.equals(this.members, sproofDocument.members) &&
        Objects.equals(this.boxes, sproofDocument.boxes) &&
        Objects.equals(this.refId, sproofDocument.refId) &&
        Objects.equals(this.allSignersSigned, sproofDocument.allSignersSigned) &&
        Objects.equals(this.allMembersSigned, sproofDocument.allMembersSigned) &&
        Objects.equals(this.focusedSigningMode, sproofDocument.focusedSigningMode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, id, updatedAt, createdAt, signaturesTypes, callbackUrl, returnUrl, returnBtnText, inPersonSigning, signingRound, state, member, members, boxes, refId, allSignersSigned, allMembersSigned, focusedSigningMode);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SproofDocument {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    signaturesTypes: ").append(toIndentedString(signaturesTypes)).append("\n");
    sb.append("    callbackUrl: ").append(toIndentedString(callbackUrl)).append("\n");
    sb.append("    returnUrl: ").append(toIndentedString(returnUrl)).append("\n");
    sb.append("    returnBtnText: ").append(toIndentedString(returnBtnText)).append("\n");
    sb.append("    inPersonSigning: ").append(toIndentedString(inPersonSigning)).append("\n");
    sb.append("    signingRound: ").append(toIndentedString(signingRound)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    member: ").append(toIndentedString(member)).append("\n");
    sb.append("    members: ").append(toIndentedString(members)).append("\n");
    sb.append("    boxes: ").append(toIndentedString(boxes)).append("\n");
    sb.append("    refId: ").append(toIndentedString(refId)).append("\n");
    sb.append("    allSignersSigned: ").append(toIndentedString(allSignersSigned)).append("\n");
    sb.append("    allMembersSigned: ").append(toIndentedString(allMembersSigned)).append("\n");
    sb.append("    focusedSigningMode: ").append(toIndentedString(focusedSigningMode)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }

}
