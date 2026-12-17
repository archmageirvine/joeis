package irvine.oeis.a347;

import irvine.oeis.AlternatingPartitionProducts;

/**
 * A347445 Number of integer partitions of n with integer reverse-alternating product.
 * @author Gregory Morse
 */
public class A347445 extends AlternatingPartitionProducts {

  /** Construct the sequence. */
  public A347445() {
    super(true, false, (q, odd) -> q.isInteger());
  }
}
