package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180795 Number of distinct solutions of Sum_{i=1..3}(x(2i-1)*x(2i)) = 0 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180795 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180795() {
    super(3, 0, 0);
  }
}
