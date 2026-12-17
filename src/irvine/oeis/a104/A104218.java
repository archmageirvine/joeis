package irvine.oeis.a104;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A104218 Sum of opposite numbers on a clock, starting at 12.
 * @author Georg Fischer
 */
public class A104218 extends FiniteSequence {

  /** Construct the sequence. */
  public A104218() {
    super(0, FINITE, IntStream.range(0, 13).map(k -> (k + 11) % 12 + (k + 5) % 12 + 2).toArray());
  }
}
