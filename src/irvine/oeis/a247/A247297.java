package irvine.oeis.a247;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A247297 Triangle read by rows: T(n,k) is the number of weighted lattice paths B(n) having k uudd strings.
 * @author Gregory Morse
 */
public class A247297 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A247297() {
    super(Mode.EXCURSION, Statistic.DOUBLE_RISE_FALL);
  }
}
