package irvine.oeis.a347;

import irvine.oeis.AlternatingPartitionProducts;

/**
 * A347704 Number of even-length integer partitions of n with integer alternating product.
 * @author Gregory Morse
 */
public class A347704 extends AlternatingPartitionProducts {

  /** Construct the sequence. */
  public A347704() {
    super(false, false, (q, odd) -> !odd && q.isInteger());
  }
}
