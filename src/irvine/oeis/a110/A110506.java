package irvine.oeis.a110;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A110506 Riordan array (1/(1-xc(2x)),xc(2x)/(1-xc(2x))), c(x) the g.f. of A000108.
 * @author Gregory Morse
 */
public class A110506 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A110506() {
    super("1/(1-x*(2/(1+sqrt(1-8*x))))", "2/(1-2*x+sqrt(1-8*x))");
  }
}
