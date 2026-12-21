package irvine.oeis.a278;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A278072 Riordan array(1/(1+x), (1-sqrt(1-4*x))/(2*x)).
 * @author Gregory Morse
 */
public class A278072 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A278072() {
    super("1/(1+x)", "(2/(1+sqrt(1-4*x)))^2");
  }
}
