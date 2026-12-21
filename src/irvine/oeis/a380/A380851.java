package irvine.oeis.a380;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A380851 Riordan array ((1-x)^(m-1), x/(1-x)) with factor r^(2*n) on row n, for m = 3/2, r = 2.
 * @author Gregory Morse
 */
public class A380851 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A380851() {
    super("sqrt(1-4*x)", "4/(1-4*x)");
  }
}
