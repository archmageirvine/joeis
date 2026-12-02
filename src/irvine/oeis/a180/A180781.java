package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180781 Number of distinct solutions of sum{i=1..10}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180781 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180781() {
    super(10, 1, 0);
  }
}
