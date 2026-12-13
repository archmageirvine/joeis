package irvine.oeis.a266;

import irvine.oeis.GreedyFibbinaryProduct;

/**
 * A266121 Lexicographically first injection of natural numbers beginning with a(1)=1 such that 1+(a(n)*a(n+1)) is a fibbinary number (A003714), i.e., has no adjacent 1's in its base-2 representation.
 * @author Gregory Morse
 */
public class A266121 extends GreedyFibbinaryProduct {

  /** Construct the sequence. */
  public A266121() {
    super(1, 1);
  }
}
