package irvine.oeis.a353;

import irvine.oeis.a000.A000045;
import irvine.oeis.gf.GreedySubsetAvoidanceSequence;

/**
 * A353966 Lexicographically earliest sequence of distinct positive integers with no finite subset summing to a positive Fibonacci number.
 * @author Gregory Morse
 */
public class A353966 extends GreedySubsetAvoidanceSequence {

  /** Construct the sequence. */
  public A353966() {
    super(1, new A000045());
  }
}
