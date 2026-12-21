package irvine.oeis.a370;

import irvine.oeis.FactorRepresentatives;

/**
 * A370645 Number of integer factorizations of n into unordered factors &gt; 1 such that only one set can be obtained by choosing a different prime factor of each factor.
 * @author Gregory Morse
 */
public class A370645 extends FactorRepresentatives {

  /** Construct the sequence. */
  public A370645() {
    super(true, Condition.UNIQUE);
  }
}
