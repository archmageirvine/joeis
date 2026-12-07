package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180785 Number of distinct solutions of sum{i=1..3}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180785 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180785() {
    super(3, 1, 1);
  }
}
