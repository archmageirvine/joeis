package irvine.oeis.a167;

import irvine.oeis.recur.NeighborRestrictedCompositions;

/**
 * A167606 Number of compositions of n where each pair of adjacent parts is relatively prime.
 * @author Gregory Morse
 */
public class A167606 extends NeighborRestrictedCompositions {

  /** Construct the sequence. */
  public A167606() {
    super(Rule.COPRIME);
  }
}
