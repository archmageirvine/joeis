package irvine.oeis.a328;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A328602 Number of necklace compositions of n where no pair of circularly adjacent parts is relatively prime.
 * @author Gregory Morse
 */
public class A328602 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A328602() {
    super(1, Rule.COMMON_FACTOR, Shape.NECKLACE);
  }
}
