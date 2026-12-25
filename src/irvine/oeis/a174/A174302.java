package irvine.oeis.a174;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A174302 Riordan array ((1-x^2c(x)^2)/(1-xc(x)-x^2c(x)^2),xc(x)), c(x) the g.f. of A000108.
 * @author Gregory Morse
 */
public class A174302 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A174302() {
    super("(1-x^2*(2/(1+sqrt(1-4*(x))))^2)/(1-x*(2/(1+sqrt(1-4*(x))))-x^2*(2/(1+sqrt(1-4*(x))))^2)", "(2/(1+sqrt(1-4*(x))))");
  }
}
