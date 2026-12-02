package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180775 Number of distinct solutions of sum{i=1..4}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180775 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180775() {
    super(4, 1, 0);
  }
}
