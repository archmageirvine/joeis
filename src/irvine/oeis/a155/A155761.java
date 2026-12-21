package irvine.oeis.a155;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A155761 Riordan array (c(2*x^2), x*c(2*x^2)) where c(x) is the g.f. of A000108.
 * @author Gregory Morse
 */
public class A155761 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A155761() {
    super("2/(1+sqrt(1-8*x^2))", "2/(1+sqrt(1-8*x^2))");
  }
}
