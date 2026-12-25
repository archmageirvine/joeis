package irvine.oeis.a353;

import irvine.oeis.a002.A002110;
import irvine.oeis.gf.GreedySubsetAvoidanceSequence;

/**
 * A353980 Lexicographically earliest sequence of distinct positive integers with no finite subset summing to a primorial number (A002110).
 * @author Gregory Morse
 */
public class A353980 extends GreedySubsetAvoidanceSequence {

  /** Construct the sequence. */
  public A353980() {
    super(1, new A002110());
  }
}
