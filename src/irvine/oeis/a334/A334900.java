package irvine.oeis.a334;

import irvine.oeis.FilterSequence;
import irvine.oeis.PracticalDivisorProducts;

/**
 * A334900 Numbers k such that k and k+2 are both bi-unitary practical numbers (A334898).
 * @author Gregory Morse
 */
public class A334900 extends FilterSequence {

  /** Construct the sequence. */
  public A334900() {
    super(1, new A334898(), k -> PracticalDivisorProducts.isBiunitary(k.longValueExact() + 2));
  }
}
