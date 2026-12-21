package irvine.oeis.a189;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A189175 Riordan matrix (1+x/sqrt(1-4*x),(1-sqrt(1-4*x))/2).
 * @author Gregory Morse
 */
public class A189175 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A189175() {
    super("1+x*(1/sqrt(1-4*x))", "(2/(1+sqrt(1-4*x)))");
  }
}
