package irvine.oeis.a401;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A401985 Triangle read by rows: Riordan array ( (1 - 2*x - sqrt(1 - 4*x - 8*x^2))/(6*x^2), (1 - 2*x - sqrt(1 - 4*x - 8*x^2))/(6*x) ).
 * @author Gregory Morse
 */
public class A401985 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A401985() {
    super("2/(1-2*x+sqrt(1-4*x-8*x^2))", "2/(1-2*x+sqrt(1-4*x-8*x^2))");
  }
}
