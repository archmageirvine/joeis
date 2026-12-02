package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180808 Number of distinct solutions of sum{i=1..6}(x(2i-1)*x(2i)) = 1 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180808 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180808() {
    super(6, 0, 1);
  }
}
