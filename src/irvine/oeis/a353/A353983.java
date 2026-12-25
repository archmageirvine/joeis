package irvine.oeis.a353;

import irvine.oeis.a000.A000108;
import irvine.oeis.gf.GreedySubsetAvoidanceSequence;

/**
 * A353983 Lexicographically earliest sequence of distinct positive integers with no finite subset summing to a Catalan number (A000108).
 * @author Gregory Morse
 */
public class A353983 extends GreedySubsetAvoidanceSequence {

  /** Construct the sequence. */
  public A353983() {
    super(1, new A000108());
  }
}
