package irvine.oeis.a188;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A188481 Riordan matrix (1/(1-4x),(1-sqrt(1-4x))/(2*sqrt(1-4x))).
 * @author Gregory Morse
 */
public class A188481 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A188481() {
    super("1/(1-4*x)", "(2/(1+sqrt(1-4*x)))*(1/sqrt(1-4*x))");
  }
}
