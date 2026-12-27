package irvine.oeis.a109;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A109193 Triangle read by rows: T(n,k) is number of Grand Motzkin paths of length n having k returns to the x-axis (i.e., d or u steps hitting the x-axis).
 * @author Gregory Morse
 */
public class A109193 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A109193() {
    super("1/(1-x)", "4*x/((1-x+sqrt(1-2*x-3*x^2))*(1-x))", 2);
  }
}
