import React from "react";
import { Building2, MapPin, Briefcase, DollarSign } from "lucide-react";
import "../JobCard.css"; // Import the CSS file

const JobCard = ({ job }) => {
  if (!job.title || !job.company || !job.location || !job.salaryMin || !job.salaryMax || !job.description || !job.applyLink) {
    return null;
  }

  const location = job.location.trim() || "Remote";
  const salary = `$${job.salaryMin} - $${job.salaryMax}`;

  return (
    <div className="job-card">
      <div className="job-card-topbar"></div>

      <div className="job-card-content">
        <div>
          <h2 className="job-title">
            <Briefcase className="icon" />
            {job.title}
          </h2>

          <p className="job-info">
            <Building2 className="icon" />
            {job.company}
          </p>

          <p className="job-info">
            <MapPin className="icon" />
            {location}
          </p>

          <p className="job-info">
            <DollarSign className="icon" />
            {salary}
          </p>

          <p
            className="job-description"
            dangerouslySetInnerHTML={{ __html: job.description }}
          ></p>

          <div className="job-tags">
            <span>Full-time</span>
            <span>Remote</span>
          </div>
        </div>

        <a href={job.applyLink} target="_blank" rel="noopener noreferrer" className="apply-btn">
          Apply Now
        </a>
      </div>
    </div>
  );
};

export default JobCard;
