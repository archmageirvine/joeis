package irvine.oeis.a353;

import irvine.oeis.gf.SubsetSumRepresentationSequence;

/**
 * A353967 a(n) is the number of ways to write n as a sum of distinct terms of A353966.
 * @author Gregory Morse
 */
public class A353967 extends SubsetSumRepresentationSequence {

  /** Construct the sequence. */
  public A353967() {
    super(0, new A353966());
  }
}
