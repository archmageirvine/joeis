package irvine.oeis.a344;

import irvine.oeis.FiniteSequence;
import irvine.oeis.StableMatchingProfiles;

/**
 * A344667 a(n) is the number of preference profiles in the stable marriage problem with 4 men and 4 women that generate n possible stable matchings.
 * @author Georg Fischer
 */
public class A344667 extends FiniteSequence {

  /** Construct the sequence. */
  public A344667() {
    super(1, FINITE, StableMatchingProfiles.distribution(4));
  }
}
