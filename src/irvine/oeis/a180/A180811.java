package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180811 Number of distinct solutions of sum{i=1..9}(x(2i-1)*x(2i)) = 1 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180811 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180811() {
    super(9, 0, 1);
  }
}
