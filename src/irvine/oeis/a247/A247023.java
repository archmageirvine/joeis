package irvine.oeis.a247;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A247023 Riordan array (1/(1-2*x), x*C(x)) where C(x) is the o.g.f. of Catalan numbers A000108.
 * @author Gregory Morse
 */
public class A247023 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A247023() {
    super("1/(1-2*x)", "(2/(1+sqrt(1-4*x)))");
  }
}
