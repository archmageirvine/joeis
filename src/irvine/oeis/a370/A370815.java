package irvine.oeis.a370;

import irvine.oeis.FactorRepresentatives;

/**
 * A370815 Number of integer factorizations of n into unordered factors &gt; 1, such that only one set can be obtained by choosing a different divisor of each factor.
 * @author Gregory Morse
 */
public class A370815 extends FactorRepresentatives {

  /** Construct the sequence. */
  public A370815() {
    super(false, Condition.UNIQUE);
  }
}
