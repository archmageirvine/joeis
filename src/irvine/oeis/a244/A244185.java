package irvine.oeis.a244;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A244185
 * @author Gregory Morse
 */
public class A244185 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A244185() {
    super(true, "ababa", "abbba", "aaaaa");
  }
}
