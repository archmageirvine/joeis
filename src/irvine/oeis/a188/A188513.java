package irvine.oeis.a188;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A188513 Riordan matrix (1/(x+sqrt(1-4x)),(1-sqrt(1-4x))/(2(x+sqrt(1-4x)))).
 * @author Gregory Morse
 */
public class A188513 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A188513() {
    super("1/(x+sqrt(1-4*x))", "(2/(1+sqrt(1-4*x)))/(x+sqrt(1-4*x))");
  }
}
