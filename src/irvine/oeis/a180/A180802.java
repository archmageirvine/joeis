package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180802 Number of distinct solutions of sum{i=1..10}(x(2i-1)*x(2i)) = 0 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180802 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180802() {
    super(10, 0, 0);
  }
}
