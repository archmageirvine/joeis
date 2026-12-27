package irvine.oeis.a328;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A328165 Numbers whose divisors do not have weakly decreasing run-lengths.
 * @author Gregory Morse
 */
public class A328165 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A328165() {
    super(1, 1, n -> DivisorPairFunctions.runIncrease(n));
  }
}
