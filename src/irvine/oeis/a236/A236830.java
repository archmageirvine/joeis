package irvine.oeis.a236;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A236830 Riordan array (1/(1-x*C(x)^3), x*C(x)), C(x) the g.f. of A000108.
 * @author Gregory Morse
 */
public class A236830 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A236830() {
    super("1/(1-x*(2/(1+sqrt(1-4*x)))^3)", "(2/(1+sqrt(1-4*x)))");
  }
}
