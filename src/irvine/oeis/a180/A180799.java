package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180799 Number of distinct solutions of sum{i=1..7}(x(2i-1)*x(2i)) = 0 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180799 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180799() {
    super(7, 0, 0);
  }
}
