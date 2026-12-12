package irvine.oeis.a089;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A089736 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n having k (1,1) steps starting at level zero (can be easily expressed also in RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A089736 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A089736() {
    super(0, Mode.PEAKLESS, Statistic.BASE_UP, 0, 0, n -> n / 3);
  }
}
