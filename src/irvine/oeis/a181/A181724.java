package irvine.oeis.a181;

import irvine.math.z.RookWalkCounts;
import irvine.oeis.LambdaSequence;

/**
 * A181724 The number of paths of a chess rook in a 8D hypercube, from (0..0) to (n..n), where the rook may move in steps that are multiples of (1,0..0), (0,1,0..0), ..., (0..0,1).
 * @author Gregory Morse
 */
public class A181724 extends LambdaSequence {

  /** Construct the sequence. */
  public A181724() {
    super(0, n -> RookWalkCounts.count(Math.toIntExact(n), 8, false));
  }
}
