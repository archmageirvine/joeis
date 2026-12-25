package irvine.oeis.a278;

import irvine.oeis.triangle.FareyNeighborStatistic;

/**
 * A278048 Let v = list of denominators of Farey series of order n (see A006843); let b(n) = Sum 1/(k*k'*(k+k')), where (k,k') are pairs of successive terms of v; a(n) = denominator of b(n).
 * @author Gregory Morse
 */
public class A278048 extends FareyNeighborStatistic {
  /** Construct the sequence. */
  public A278048() {
    super(1, true);
  }
}
