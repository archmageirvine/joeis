package irvine.oeis.a098;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A098071 Triangle read by rows: T(n,k) is number of peakless Motzkin paths of length n and having k uhh...hd's starting at level 0, where u=(1,1), h=(1,0) and d=(1,-1) (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A098071 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A098071() {
    super(0, Mode.PEAKLESS, Statistic.BASE_HUMP, 0, 0, n -> n / 3);
  }
}
