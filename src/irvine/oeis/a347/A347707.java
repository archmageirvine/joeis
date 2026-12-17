package irvine.oeis.a347;

import irvine.oeis.AlternatingPartitionProducts;

/**
 * A347707 Number of distinct possible integer reverse-alternating products of integer partitions of n.
 * @author Gregory Morse
 */
public class A347707 extends AlternatingPartitionProducts {

  /** Construct the sequence. */
  public A347707() {
    super(true, true, (q, odd) -> q.isInteger());
  }
}
