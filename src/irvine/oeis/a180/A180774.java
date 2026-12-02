package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180774 Number of distinct solutions of sum{i=1..3}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180774 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180774() {
    super(3, 1, 0);
  }
}
