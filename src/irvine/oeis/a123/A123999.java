package irvine.oeis.a123;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A123999 Number of ordered ways of writing n as a sum of 4 squares of nonnegative numbers less than 4.
 * @author Gregory Morse
 */
public class A123999 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A123999() {
    super(0, 2, 0, 3, false, n -> 4, n -> n);
  }
}
