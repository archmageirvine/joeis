package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180812 Number of distinct solutions of sum{i=1..10}(x(2i-1)*x(2i)) = 1 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180812 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180812() {
    super(10, 0, 1);
  }
}
