package irvine.oeis.a168;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A168377 Riordan array (1/(1 + x), x*c(x)), where c(x) is the o.g.f. of Catalan numbers A000108.
 * @author Gregory Morse
 */
public class A168377 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A168377() {
    super("1/(1+x)", "(2/(1+sqrt(1-4*x)))");
  }
}
