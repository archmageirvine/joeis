package irvine.oeis.a363;

import irvine.oeis.triangle.FareyRowStatistics;

/**
 * A363300 Number of fractions of the Farey sequence of order n, F_n, that can be expressed as x/y, where y = #{F_n} - 1.
 * @author Gregory Morse
 */
public class A363300 extends FareyRowStatistics {
  /** Construct the sequence. */
  public A363300() {
    super(4);
  }
}
