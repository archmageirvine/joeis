package irvine.oeis.a187;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A187926 Riordan matrix (1/(1-4x),(1-sqrt(1-4x))/2).
 * @author Gregory Morse
 */
public class A187926 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A187926() {
    super("1/(1-4*x)", "(2/(1+sqrt(1-4*x)))");
  }
}
