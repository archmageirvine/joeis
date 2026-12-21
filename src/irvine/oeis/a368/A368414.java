package irvine.oeis.a368;

import irvine.oeis.FactorRepresentatives;

/**
 * A368414 Number of factorizations of n into positive integers &gt; 1 such that it is possible to choose a different prime factor of each factor.
 * @author Gregory Morse
 */
public class A368414 extends FactorRepresentatives {

  /** Construct the sequence. */
  public A368414() {
    super(true, Condition.ANY);
  }
}
