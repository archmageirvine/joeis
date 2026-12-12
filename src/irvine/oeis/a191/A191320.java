package irvine.oeis.a191;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A191320 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths of length n (i.e., Motzkin paths of length n with no (1,0) steps at positive heights) with k HUs, where U=(1,1) and H=(1,0).
 * @author Gregory Morse
 */
public class A191320 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A191320() {
    super(0, Mode.DISPERSED, Statistic.HU, 0, 0, n -> n / 3);
  }
}
