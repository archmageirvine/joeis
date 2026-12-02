package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180780 Number of distinct solutions of sum{i=1..9}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180780 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180780() {
    super(9, 1, 0);
  }
}
