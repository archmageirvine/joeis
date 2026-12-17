package irvine.oeis.a032;

import irvine.oeis.transform.DistinctPartArrangements;

/**
 * A032022 Number of compositions (ordered partitions) of n into distinct parts &gt;= 2.
 * @author Sean A. Irvine
 */
public class A032022 extends DistinctPartArrangements {

  /** Construct the sequence. */
  public A032022() {
    super(2, 1, false);
  }
}
