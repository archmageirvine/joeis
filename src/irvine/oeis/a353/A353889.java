package irvine.oeis.a353;

import irvine.oeis.a000.A000079;
import irvine.oeis.gf.GreedySubsetAvoidanceSequence;

/**
 * A353889 Lexicographically earliest sequence of distinct positive integers with no finite subset summing to a power of 2.
 * @author Gregory Morse
 */
public class A353889 extends GreedySubsetAvoidanceSequence {

  /** Construct the sequence. */
  public A353889() {
    super(1, new A000079());
  }
}
