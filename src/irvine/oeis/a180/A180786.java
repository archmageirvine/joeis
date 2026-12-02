package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180786 Number of distinct solutions of sum{i=1..4}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180786 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180786() {
    super(4, 1, 1);
  }
}
