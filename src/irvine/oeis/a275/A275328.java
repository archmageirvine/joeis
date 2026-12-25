package irvine.oeis.a275;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A275328 Triangle read by rows, Riordan array [1, (1+x/(1-4*x^2))/sqrt(1-4*x^2)].
 * @author Gregory Morse
 */
public class A275328 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A275328() {
    super("1", "((1+x/(1-4*x^2))/sqrt(1-4*x^2)-1)/x");
  }
}
