package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180829 Number of distinct solutions of sum{i=1..6}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180829 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180829() {
    super(6, 2, 1);
  }
}
