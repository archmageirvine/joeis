package irvine.oeis.a371;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A371300 Triangle read by rows: Riordan array (1/(1 - x), (1 + x)/(1 - x - x^2)).
 * @author Gregory Morse
 */
public class A371300 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A371300() {
    super("1/(1-x)", "(2+x)/(1-x-x^2)");
  }
}
