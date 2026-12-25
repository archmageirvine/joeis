package irvine.oeis.a278;

import irvine.oeis.triangle.FareyNeighborStatistic;

/**
 * A278046 Let v = list of denominators of Farey series of order n (see A006843); a(n) = sum of products of adjacent terms of v.
 * @author Gregory Morse
 */
public class A278046 extends FareyNeighborStatistic {
  /** Construct the sequence. */
  public A278046() {
    super(0, false);
  }
}
