package irvine.oeis.a347;

import irvine.oeis.AlternatingPartitionProducts;

/**
 * A347461 Number of distinct possible alternating products of integer partitions of n.
 * @author Gregory Morse
 */
public class A347461 extends AlternatingPartitionProducts {

  /** Construct the sequence. */
  public A347461() {
    super(false, true, (q, odd) -> true);
  }
}
