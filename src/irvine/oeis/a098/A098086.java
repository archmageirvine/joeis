package irvine.oeis.a098;

import irvine.oeis.triangle.PeaklessMotzkinTriangle;

/**
 * A098086 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths in which the k-th step is the leftmost (1,0)-step (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A098086 extends PeaklessMotzkinTriangle {

  /** Construct the sequence. */
  public A098086() {
    super(1, Statistic.FIRST);
  }
}
