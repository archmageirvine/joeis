package irvine.oeis.a353;

import irvine.oeis.a000.A000079;
import irvine.oeis.gf.GreedySubsetAvoidanceSequence;

/**
 * A353919 Numbers that are not the sum of distinct terms of A353889.
 * @author Gregory Morse
 */
public class A353919 extends GreedySubsetAvoidanceSequence {

  /** Construct the sequence. */
  public A353919() {
    super(1, new A000079(), true);
  }
}
