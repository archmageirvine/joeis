package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a062.A062977;

/**
 * A402974 Numbers k with distinct exponents in their prime factorizations such that A062977(k) does not divide k.
 * @author Gregory Morse
 */
public class A402974 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A402974() {
    super(1, 1, new A062977(), (k, d) -> !d.isZero() && !Z.valueOf(k).mod(d).isZero());
  }
}
