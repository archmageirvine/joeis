package irvine.oeis.a191;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A191314 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths (i.e., Motzkin paths with no (1,0) steps at positive heights) of length n and height k.
 * @author Gregory Morse
 */
public class A191314 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A191314() {
    super(0, Mode.DISPERSED, Statistic.MAX_HEIGHT, 0, 0, n -> n / 2);
  }
}
