package irvine.oeis.a328;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A328597 Number of necklace compositions of n where every pair of adjacent parts (including the last with the first) is relatively prime.
 * @author Gregory Morse
 */
public class A328597 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A328597() {
    super(1, Rule.COPRIME, Shape.NECKLACE);
  }
}
