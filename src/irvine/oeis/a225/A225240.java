package irvine.oeis.a225;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A225240 The squares on a chessboard that are white, counting from top left corner and down.
 * @author Georg Fischer
 */
public class A225240 extends FiniteSequence {

  /** Construct the sequence. */
  public A225240() {
    super(1, FINITE, IntStream.range(0, 64).filter(k -> ((k / 8 + k % 8) & 1) == 0).map(k -> k + 1).toArray());
  }
}
