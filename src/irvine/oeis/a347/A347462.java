package irvine.oeis.a347;

import irvine.oeis.AlternatingPartitionProducts;

/**
 * A347462 Number of distinct possible reverse-alternating products of integer partitions of n.
 * @author Gregory Morse
 */
public class A347462 extends AlternatingPartitionProducts {

  /** Construct the sequence. */
  public A347462() {
    super(true, true, (q, odd) -> true);
  }
}
