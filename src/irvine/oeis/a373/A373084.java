package irvine.oeis.a373;

import irvine.math.z.FactorialFractions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A373084 Numbers k such that the sums of digits of k and 1/k in factorial base (A007623) are equal.
 * @author Gregory Morse
 */
public class A373084 extends FilterSequence {

  /** Construct the sequence. */
  public A373084() {
    super(1, new A001477().skip(1), FactorialFractions::equalDigitSums);
  }
}
