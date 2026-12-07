package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180814 Number of distinct solutions of Sum_{i=1..2}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180814 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180814() {
    super(2, 2, 0);
  }
}
