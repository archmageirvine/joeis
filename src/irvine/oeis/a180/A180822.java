package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180822 Number of distinct solutions of sum{i=1..10}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180822 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180822() {
    super(10, 2, 0);
  }
}
