package irvine.oeis.a278;

import irvine.oeis.triangle.FareyNeighborStatistic;

/**
 * A278052 Let v = list of denominators of Farey series of order n (see A006843); let b(n) = Sum k*k'/(k+k'), where (k,k') are pairs of successive terms of v; a(n) = numerator of b(n).
 * @author Gregory Morse
 */
public class A278052 extends FareyNeighborStatistic {
  /** Construct the sequence. */
  public A278052() {
    super(3, false);
  }
}
