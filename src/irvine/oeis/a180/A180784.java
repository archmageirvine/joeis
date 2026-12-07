package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180784 Number of distinct solutions of sum{i=1..2}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180784 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180784() {
    super(2, 1, 1);
  }
}
