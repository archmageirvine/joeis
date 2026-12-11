package irvine.oeis.a089;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A089741 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n containing k UHH...HD's, where U=(1,1), D=(1,-1) and H=(1,0) (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A089741 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A089741() {
    super(0, Mode.PEAKLESS, Statistic.HUMP, 0, 0, n -> n / 3);
  }
}
