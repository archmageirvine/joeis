package irvine.oeis.a032;

import irvine.oeis.transform.DistinctPartArrangements;

/**
 * A032228 Number of ways to partition n elements into pie slices of different sizes allowing the pie to be turned over.
 * @author Sean A. Irvine
 */
public class A032228 extends DistinctPartArrangements {

  /** Construct the sequence. */
  public A032228() {
    super(1, 1, true);
  }
}
