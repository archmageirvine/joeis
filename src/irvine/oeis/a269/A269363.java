package irvine.oeis.a269;

import irvine.oeis.GreedyFibbinaryProduct;

/**
 * A269363 Lexicographically first injection of natural numbers beginning with a(1)=3 such that for all n &gt;= 1, a(n)*a(n+1) is a fibbinary number (A003714), i.e., has no adjacent 1's in its base-2 representation.
 * @author Gregory Morse
 */
public class A269363 extends GreedyFibbinaryProduct {

  /** Construct the sequence. */
  public A269363() {
    super(3, 0);
  }
}
