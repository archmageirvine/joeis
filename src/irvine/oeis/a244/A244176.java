package irvine.oeis.a244;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A244176
 * @author Gregory Morse
 */
public class A244176 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A244176() {
    super(false, "ababa", "abbba", "aaaaa");
  }
}
