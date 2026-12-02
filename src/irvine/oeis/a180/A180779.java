package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180779 Number of distinct solutions of sum{i=1..8}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180779 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180779() {
    super(8, 1, 0);
  }
}
