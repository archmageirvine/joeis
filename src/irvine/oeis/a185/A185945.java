package irvine.oeis.a185;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A185945 Riordan array ( (1/(1-x))^m , x*A000108(x) ), m =4.
 * @author Gregory Morse
 */
public class A185945 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A185945() {
    super("1/(1-x)^4", "(2/(1+sqrt(1-4*x)))");
  }
}
