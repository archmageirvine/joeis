package irvine.oeis.a110;

import irvine.oeis.triangle.DelannoyPathStatisticTriangle;

/**
 * A110446 Triangle of Delannoy paths counted by number of diagonal steps not preceded by an east step.
 * @author Gregory Morse
 */
public class A110446 extends DelannoyPathStatisticTriangle {

  /** Construct the sequence. */
  public A110446() {
    super(Statistic.OTHER_DIAGONAL, n -> n + 1);
  }
}
