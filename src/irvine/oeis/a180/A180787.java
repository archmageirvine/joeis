package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180787 Number of distinct solutions of sum{i=1..5}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180787 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180787() {
    super(5, 1, 1);
  }
}
