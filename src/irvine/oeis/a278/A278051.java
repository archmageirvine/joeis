package irvine.oeis.a278;

import irvine.oeis.triangle.FareyNeighborStatistic;

/**
 * A278051 Let v = list of denominators of Farey series of order n (see A006843); let b(n) = Sum 1/(k+k'), where (k,k') are pairs of successive terms of v; a(n) = denominator of b(n).
 * @author Gregory Morse
 */
public class A278051 extends FareyNeighborStatistic {
  /** Construct the sequence. */
  public A278051() {
    super(2, true);
  }
}
