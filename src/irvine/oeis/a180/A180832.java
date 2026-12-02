package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180832 Number of distinct solutions of sum{i=1..9}(x(2i-1)*x(2i)) = 1 (mod n), with x() only in 2..n-2.
 * @author Gregory Morse
 */
public class A180832 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180832() {
    super(9, 2, 1);
  }
}
