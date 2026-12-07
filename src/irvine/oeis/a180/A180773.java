package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180773 Number of distinct solutions of Sum_{i=1..2} (x(2i-1)*x(2i)) = 0 (mod n), with x() only in 1..n-1.
 * @author Gregory Morse
 */
public class A180773 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180773() {
    super(2, 1, 0);
  }
}
