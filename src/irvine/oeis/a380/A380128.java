package irvine.oeis.a380;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A380128 Triangle read by rows: Riordan array (1/(C(x)*sqrt(1-4*x)), x/C(x)) where C(x) is g.f. of A000108.
 * @author Gregory Morse
 */
public class A380128 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A380128() {
    super("(1/sqrt(1-4*x))/(2/(1+sqrt(1-4*x)))", "1/(2/(1+sqrt(1-4*x)))");
  }
}
