package irvine.oeis.a244;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A244702
 * @author Gregory Morse
 */
public class A244702 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A244702() {
    super(true, "ababa", "abbba");
  }
}
