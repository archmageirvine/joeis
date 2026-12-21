package irvine.oeis.a368;

import irvine.oeis.FactorRepresentatives;

/**
 * A368413 Number of factorizations of n into positive integers &gt; 1 such that it is not possible to choose a different prime factor of each factor.
 * @author Gregory Morse
 */
public class A368413 extends FactorRepresentatives {

  /** Construct the sequence. */
  public A368413() {
    super(true, Condition.NONE);
  }
}
