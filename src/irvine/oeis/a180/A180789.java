package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180789 Number of distinct solutions of sum{i=1..7}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180789 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180789() {
    super(7, 1, 1);
  }
}
