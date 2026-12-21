package irvine.oeis.a167;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A167772 Riordan array (c(x)/(1+x*c(x)), x*c(x)), c(x) the g.f. of A000108.
 * @author Gregory Morse
 */
public class A167772 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A167772() {
    super("(2/(1+sqrt(1-4*x)))/(1+x*(2/(1+sqrt(1-4*x))))", "(2/(1+sqrt(1-4*x)))");
  }
}
