package irvine.oeis.a353;

import irvine.oeis.a000.A000045;
import irvine.oeis.gf.GreedySubsetAvoidanceSequence;

/**
 * A353968 Numbers that are not the sum of distinct terms of A353966.
 * @author Gregory Morse
 */
public class A353968 extends GreedySubsetAvoidanceSequence {

  /** Construct the sequence. */
  public A353968() {
    super(1, new A000045(), true);
  }
}
