package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180794 Number of distinct solutions of sum{i=1..2}(x(2i-1)*x(2i)) = 0 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180794 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180794() {
    super(2, 0, 0);
  }
}
