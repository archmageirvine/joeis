package irvine.oeis.a237;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A237619 Riordan array (1/(1+x*c(x)), x*c(x)) where c(x) is the g.f. of Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A237619 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A237619() {
    super("1/(1+x*(2/(1+sqrt(1-4*x))))", "(2/(1+sqrt(1-4*x)))");
  }
}
