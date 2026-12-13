package irvine.oeis.a269;

import irvine.oeis.GreedyFibbinaryProduct;

/**
 * A269361 Lexicographically first injection of natural numbers beginning with a(1)=1 such that a(n)*a(n+1) is a fibbinary number (A003714), i.e., has no adjacent 1's in its base-2 representation.
 * @author Gregory Morse
 */
public class A269361 extends GreedyFibbinaryProduct {

  /** Construct the sequence. */
  public A269361() {
    super(1, 0);
  }
}
