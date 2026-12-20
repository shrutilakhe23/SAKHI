<form action="/user/complaints/submit"
      method="post"
      enctype="multipart/form-data">

    <input type="hidden"
           name="${_csrf.parameterName}"
           value="${_csrf.token}">

    <!-- Complaint Title -->
    <label>Complaint Title</label>
    <input type="text"
           name="title"
           maxlength="150"
           required
           placeholder="Enter complaint title">

    <!-- Complaint Category -->
    <label>Complaint Category</label>
    <select name="category" required>
        <option value="">Select Category</option>
        <option value="DOMESTIC_VIOLENCE">Domestic Violence</option>
        <option value="HARASSMENT">Harassment</option>
        <option value="CYBER_CRIME">Cyber Crime</option>
        <option value="WORKPLACE_HARASSMENT">Workplace Harassment</option>
        <option value="DOWRY">Dowry</option>
        <option value="STALKING">Stalking</option>
        <option value="OTHER">Other</option>
    </select>

    <!-- Complaint Description -->
    <label>Complaint Description</label>
    <textarea name="description"
              maxlength="3000"
              required
              placeholder="Describe your concern..."></textarea>

    <!-- Upload Evidence -->
    <div class="form-group">

        <label for="attachment">Upload Evidence</label>

        <input type="file"
               id="attachment"
               name="attachment"
               accept=".pdf,.jpg,.jpeg,.png">

        <small>
            Allowed: PDF, JPG, JPEG, PNG. Maximum size: 5 MB.
        </small>

    </div>

    <!-- Submit Button -->
    <button type="submit" class="complaint-submit">
        Submit Complaint
    </button>

</form>