package irvine.oeis.a378;

import irvine.oeis.a217.A217831;
import irvine.oeis.triangle.RowPartialSumTriangle;

/**
 * A378068 Table read by row: T(n, k) = Sum_{j=0..k} A217831(n, j). Partial row sums of Euclid's triangle.
 * @author Gregory Morse
 */
public class A378068 extends RowPartialSumTriangle {

  /** Construct the sequence. */
  public A378068() {
    super(new A217831());
  }
}
