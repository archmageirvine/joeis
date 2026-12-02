package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180833 Number of distinct solutions of sum{i=1..10}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180833 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180833() {
    super(10, 2, 1);
  }
}
