package irvine.oeis.a354;

import irvine.oeis.a000.A000129;
import irvine.oeis.gf.GreedySubsetAvoidanceSequence;

/**
 * A354005 Lexicographically earliest sequence of distinct positive integers with no finite subset summing to a positive Pell number (A000129).
 * @author Gregory Morse
 */
public class A354005 extends GreedySubsetAvoidanceSequence {

  /** Construct the sequence. */
  public A354005() {
    super(1, new A000129());
  }
}
