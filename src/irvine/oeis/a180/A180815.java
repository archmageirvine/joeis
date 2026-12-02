package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180815 Number of distinct solutions of sum{i=1..3}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180815 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180815() {
    super(3, 2, 0);
  }
}
