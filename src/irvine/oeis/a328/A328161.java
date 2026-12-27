package irvine.oeis.a328;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A328161 Numbers n that are prime or whose proper divisors (greater than 1 and less than n) have no consecutive divisibilities.
 * @author Gregory Morse
 */
public class A328161 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A328161() {
    super(1, 1, n -> DivisorPairFunctions.noChain(n));
  }
}
