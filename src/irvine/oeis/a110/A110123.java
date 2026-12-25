package irvine.oeis.a110;

import irvine.oeis.triangle.DelannoyPathStatisticTriangle;

/**
 * A110123 Triangle read by rows: T(n,k) is the number of Delannoy paths of length n, having k EE's and NN's crossing the line y = x (i.e., two consecutive E steps from the line y = x+1 to the line y = x-1 or two consecutive N steps from the line y = x-1 to the line y = x+1).
 * @author Gregory Morse
 */
public class A110123 extends DelannoyPathStatisticTriangle {

  /** Construct the sequence. */
  public A110123() {
    super(Statistic.CROSSING, n -> Math.max(1, n));
  }
}
