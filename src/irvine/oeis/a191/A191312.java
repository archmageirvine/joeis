package irvine.oeis.a191;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A191312 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths (i.e., Motzkin paths with no (1,0) steps at positive heights) of length n having abscissa of the first return to the horizontal axis equal to k (assumed to be 0 if there are no such returns).
 * @author Gregory Morse
 */
public class A191312 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A191312() {
    super(0, Mode.DISPERSED, Statistic.FIRST_RETURN, 0, 0, n -> n);
  }
}
