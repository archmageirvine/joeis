package irvine.oeis.a180;

import irvine.oeis.ModularProductSumSequence;

/**
 * A180798 Number of distinct solutions of sum{i=1..6}(x(2i-1)*x(2i)) = 0 (mod n), with x() in 0..n-1.
 * @author Gregory Morse
 */
public class A180798 extends ModularProductSumSequence {

  /** Construct the sequence. */
  public A180798() {
    super(6, 0, 0);
  }
}
