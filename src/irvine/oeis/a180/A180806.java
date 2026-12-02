package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180806 Number of distinct solutions of sum{i=1..4}(x(2i-1)*x(2i)) = 1 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180806 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180806() {
    super(4, 0, 1);
  }
}
