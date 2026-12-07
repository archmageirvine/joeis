package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180820 Number of distinct solutions of sum{i=1..8}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180820 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180820() {
    super(8, 2, 0);
  }
}
