package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180788 Number of distinct solutions of Sum_{i=1..6} x(2*i-1)*x(2*i) = 1 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180788 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180788() {
    super(6, 1, 1);
  }
}
