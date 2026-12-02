package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180805 Number of distinct solutions of sum{i=1..3}(x(2i-1)*x(2i)) = 1 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180805 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180805() {
    super(3, 0, 1);
  }
}
