package irvine.oeis.a122;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A122897 Riordan array (1/(1-x), c(x)-1) where c(x) is the g.f. of A000108.
 * @author Gregory Morse
 */
public class A122897 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A122897() {
    super("1/(1-x)", "(2/(1+sqrt(1-4*x)))^2");
  }
}
