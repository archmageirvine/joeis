package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180819 Number of distinct solutions of sum{i=1..7}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180819 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180819() {
    super(7, 2, 0);
  }
}
