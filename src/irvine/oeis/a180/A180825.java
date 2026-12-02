package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180825 Number of distinct solutions of sum{i=1..2}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180825 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180825() {
    super(2, 2, 1);
  }
}
