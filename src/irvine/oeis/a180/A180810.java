package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180810 Number of distinct solutions of sum{i=1..8}(x(2i-1)*x(2i)) = 1 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180810 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180810() {
    super(8, 0, 1);
  }
}
