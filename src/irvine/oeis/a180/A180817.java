package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180817 Number of distinct solutions of sum{i=1..5}(x(2i-1)*x(2i)) = 0 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180817 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180817() {
    super(5, 2, 0);
  }
}
