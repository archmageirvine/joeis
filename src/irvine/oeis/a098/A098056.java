package irvine.oeis.a098;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A098056 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n containing k subwords of the type uh^ju, dH^jd, or dh^ju for some j&gt;0, where u=(1,1), d=(1,-1) and h=(1,0) (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A098056 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A098056() {
    super(0, Mode.PEAKLESS, Statistic.NOT_HUMP_AFTER_GAP, 0, 0, null);
  }
}
