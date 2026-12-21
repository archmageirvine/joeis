package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185944 Riordan array ( (1/(1-x))^m , x*A000108(x) ), m = 3.
 * @author Gregory Morse
 */
public class A185944 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185944() {
    super("1/(1-x)^3", "(2/(1+sqrt(1-4*x)))");
  }
}
