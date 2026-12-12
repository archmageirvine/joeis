package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097854 Triangle read by rows: T(n,k) = number of Motzkin paths of length n and having abscissa of first return (i.e., first down step hitting the x-axis) equal to k (k&gt;0); T(n,0)=1 (accounts for the paths consisting only of level steps).
 * @author Gregory Morse
 */
public class A097854 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097854() {
    super(0, Mode.MOTZKIN, Statistic.FIRST_RETURN, 0, 0, n -> n);
  }
}
