package irvine.oeis.a275;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A275327 Triangle read by rows, Riordan array (1, (2+(x-1)/(2*x^2)*(1-sqrt(1-4*x^2)))/ sqrt(1-4*x^2)).
 * @author Gregory Morse
 */
public class A275327 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A275327() {
    super("1", "((2+(x-1)*(2/(1+sqrt(1-4*(x^2)))))/sqrt(1-4*x^2)-1)/x");
  }
}
