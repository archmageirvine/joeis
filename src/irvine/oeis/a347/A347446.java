package irvine.oeis.a347;

import irvine.oeis.AlternatingPartitionProducts;

/**
 * A347446 Number of integer partitions of n with integer alternating product.
 * @author Gregory Morse
 */
public class A347446 extends AlternatingPartitionProducts {

  /** Construct the sequence. */
  public A347446() {
    super(false, false, (q, odd) -> q.isInteger());
  }
}
