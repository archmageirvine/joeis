package irvine.oeis.a225;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A225773 The squares on a chessboard that are black, counting from top left corner and down.
 * @author Georg Fischer
 */
public class A225773 extends FiniteSequence {

  /** Construct the sequence. */
  public A225773() {
    super(1, FINITE, IntStream.range(0, 64).filter(k -> ((k / 8 + k % 8) & 1) == 1).map(k -> k + 1).toArray());
  }
}
