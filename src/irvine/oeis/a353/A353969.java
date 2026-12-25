package irvine.oeis.a353;

import irvine.oeis.a000.A000142;
import irvine.oeis.gf.GreedySubsetAvoidanceSequence;

/**
 * A353969 Lexicographically earliest sequence of distinct positive integers with no finite subset summing to a factorial number (A000142).
 * @author Gregory Morse
 */
public class A353969 extends GreedySubsetAvoidanceSequence {

  /** Construct the sequence. */
  public A353969() {
    super(1, new A000142());
  }
}
