package irvine.oeis.a187;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A187002 Triangle T(n,m): column m is the expansion of (x+2*x^2+3*x^3+3*x^4+2*x^5+x^6)^m.
 * @author Gregory Morse
 */
public class A187002 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A187002() {
    super("1+2*x+3*x^2+3*x^3+2*x^4+x^5", "1+2*x+3*x^2+3*x^3+2*x^4+x^5");
    setOffset(1);
  }
}
