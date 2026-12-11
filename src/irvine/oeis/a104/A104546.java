package irvine.oeis.a104;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A104546 Triangle read by rows: T(n,k) is the number of Schroeder paths of length 2n and having k platforms (i.e., UHD, UHHD, UHHHD, ..., where U=(1,1), D=(1,-1), H=(2,0)).
 * @author Gregory Morse
 */
public class A104546 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A104546() {
    super(0, Mode.SCHROEDER, Statistic.PLATFORM, 0, 0, n -> n / 2);
  }
}
