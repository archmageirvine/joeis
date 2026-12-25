package irvine.oeis.a341;

import irvine.oeis.a000.A000556;
import irvine.oeis.triangle.BinomialScaledTriangle;

/**
 * A341723 Triangle read by rows: coefficients of expansion of certain weighted sums P_1(n,k) of Fibonacci numbers as a sum of powers.
 * @author Gregory Morse
 */
public class A341723 extends BinomialScaledTriangle {

  /** Construct the sequence. */
  public A341723() {
    super(new A000556(), true);
  }
}
