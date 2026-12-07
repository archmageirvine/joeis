package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180800 Number of distinct solutions of sum{i=1..8}(x(2i-1)*x(2i)) = 0 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180800 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180800() {
    super(8, 0, 0);
  }
}
