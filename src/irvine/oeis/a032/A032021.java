package irvine.oeis.a032;

import irvine.oeis.transform.DistinctPartArrangements;

/**
 * A032021 Number of compositions (ordered partitions) of n into distinct odd parts.
 * @author Sean A. Irvine
 */
public class A032021 extends DistinctPartArrangements {

  /** Construct the sequence. */
  public A032021() {
    super(1, 2, false);
  }
}
