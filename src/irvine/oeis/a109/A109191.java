package irvine.oeis.a109;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A109191 Triangle read by rows: T(n,k) is number of Grand Motzkin paths of length n having k hills (i.e., ud's starting at level 0). (A Grand Motzkin path is a path in the half-plane x&gt;=0, starting at (0,0), ending at (n,0) and consisting of steps u=(1,1), d=(1,-1) and h=(1,0).).
 * @author Gregory Morse
 */
public class A109191 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A109191() {
    super("1/(x^2+sqrt(1-2*x-3*x^2))", "x/(x^2+sqrt(1-2*x-3*x^2))", 2);
  }
}
