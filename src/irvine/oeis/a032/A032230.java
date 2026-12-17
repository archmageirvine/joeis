package irvine.oeis.a032;

import irvine.oeis.transform.DistinctPartArrangements;

/**
 * A032230 Number of ways to partition n elements into pie slices of different sizes of at least 2 allowing the pie to be turned over.
 * @author Sean A. Irvine
 */
public class A032230 extends DistinctPartArrangements {

  /** Construct the sequence. */
  public A032230() {
    super(2, 1, true);
  }
}
