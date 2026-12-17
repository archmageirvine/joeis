package irvine.oeis.a032;

import irvine.oeis.transform.DistinctPartArrangements;

/**
 * A032229 Number of ways to partition n elements into pie slices of different odd sizes allowing the pie to be turned over.
 * @author Sean A. Irvine
 */
public class A032229 extends DistinctPartArrangements {

  /** Construct the sequence. */
  public A032229() {
    super(1, 2, true);
  }
}
