package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185675 Riordan array ( (1+x)/(1-x-x^2), x*A000108(x) ).
 * @author Gregory Morse
 */
public class A185675 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185675() {
    super("((1+x)/(1-x-x^2))", "(2/(1+sqrt(1-4*x)))");
  }
}
