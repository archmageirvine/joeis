package irvine.oeis.a341;

import irvine.oeis.a000.A000557;
import irvine.oeis.triangle.BinomialScaledTriangle;

/**
 * A341724 Triangle read by rows: coefficients of expansion of certain sums P_2(n,k) of Fibonacci numbers as a sum of powers.
 * @author Gregory Morse
 */
public class A341724 extends BinomialScaledTriangle {

  /** Construct the sequence. */
  public A341724() {
    super(new A000557(), true);
  }
}
