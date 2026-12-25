package irvine.oeis.a168;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A168151 Riordan array (1/u,(1-u)/2), u=sqrt(1-4x+4*x^3).
 * @author Gregory Morse
 */
public class A168151 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A168151() {
    super("1/sqrt(1-4*x+4*x^3)", "2*(1-x^2)/(1+sqrt(1-4*x+4*x^3))");
  }
}
