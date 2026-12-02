package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180792 Number of distinct solutions of sum{i=1..10}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180792 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180792() {
    super(10, 1, 1);
  }
}
