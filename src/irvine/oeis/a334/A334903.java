package irvine.oeis.a334;

import irvine.oeis.FilterSequence;
import irvine.oeis.PracticalDivisorProducts;

/**
 * A334903 Numbers k such that k and k+2 are both infinitary practical numbers (A334901).
 * @author Gregory Morse
 */
public class A334903 extends FilterSequence {

  /** Construct the sequence. */
  public A334903() {
    super(1, new A334901(), k -> PracticalDivisorProducts.isInfinitary(k.longValueExact() + 2));
  }
}
