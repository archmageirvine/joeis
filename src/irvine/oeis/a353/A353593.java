package irvine.oeis.a353;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A353593 Triangle read by rows. The Riordan square of the tetranacci numbers (A000078).
 * @author Gregory Morse
 */
public class A353593 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A353593() {
    super("(1/(1-x-x^2-x^3-x^4))", "(((1/(1-x-x^2-x^3-x^4)))-1)/x");
  }
}
