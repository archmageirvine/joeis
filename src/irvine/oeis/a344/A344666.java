package irvine.oeis.a344;

import irvine.oeis.FiniteSequence;
import irvine.oeis.StableMatchingProfiles;

/**
 * A344666 a(n) is the number of preference profiles in the stable marriage problem with 3 men and 3 women that generate n possible stable matchings.
 * @author Georg Fischer
 */
public class A344666 extends FiniteSequence {

  /** Construct the sequence. */
  public A344666() {
    super(1, FINITE, StableMatchingProfiles.distribution(3));
  }
}
