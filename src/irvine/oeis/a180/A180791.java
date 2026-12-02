package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180791 Number of distinct solutions of sum{i=1..9}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180791 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180791() {
    super(9, 1, 1);
  }
}
