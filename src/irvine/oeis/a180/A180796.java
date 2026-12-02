package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180796 Number of distinct solutions of sum{i=1..4}(x(2i-1)*x(2i)) = 0 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180796 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180796() {
    super(4, 0, 0);
  }
}
