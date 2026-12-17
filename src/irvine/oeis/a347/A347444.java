package irvine.oeis.a347;

import irvine.oeis.AlternatingPartitionProducts;

/**
 * A347444 Number of odd-length integer partitions of n with integer alternating product.
 * @author Gregory Morse
 */
public class A347444 extends AlternatingPartitionProducts {

  /** Construct the sequence. */
  public A347444() {
    super(false, false, (q, odd) -> odd && q.isInteger());
  }
}
