package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180830 Number of distinct solutions of sum{i=1..7}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180830 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180830() {
    super(7, 2, 1);
  }
}
