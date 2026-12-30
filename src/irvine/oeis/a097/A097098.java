package irvine.oeis.a097;

import irvine.oeis.triangle.PeaklessMotzkinTriangle;

/**
 * A097098 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths of length n and having a total of k level steps (1,0) to the left of the first (1,1) step and to the right of the last (1,-1) step (i.e., total length of the two tails is k; can be easily expressed in terms of RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A097098 extends PeaklessMotzkinTriangle {

  /** Construct the sequence. */
  public A097098() {
    super(0, Statistic.TAILS);
  }
}
