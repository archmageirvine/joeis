package irvine.oeis.a109;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A109195 Triangle read by rows: T(n,k) is number of Grand Motzkin paths of length n having k returns to the x-axis from above (i.e., d steps hitting the x-axis).
 * @author Gregory Morse
 */
public class A109195 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A109195() {
    super("2/(1-x+sqrt(1-2*x-3*x^2))", "4*x/(1-x+sqrt(1-2*x-3*x^2))^2", 2);
  }
}
