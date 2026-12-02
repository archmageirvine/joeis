package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180807 Number of distinct solutions of sum{i=1..5}(x(2i-1)*x(2i)) = 1 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180807 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180807() {
    super(5, 0, 1);
  }
}
