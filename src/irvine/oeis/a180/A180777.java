package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180777 Number of distinct solutions of sum{i=1..6}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180777 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180777() {
    super(6, 1, 0);
  }
}
