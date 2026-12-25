package irvine.oeis.a246;

import irvine.math.z.RookWalkCounts;
import irvine.oeis.LambdaSequence;

/**
 * A246623 Number of paths of a chess rook in an n-dimensional hypercube from (0...0) to (n...n) where the rook may move in steps that are multiples of (1,0..0), (0,1,0..0), ..., (0..0,1).
 * @author Gregory Morse
 */
public class A246623 extends LambdaSequence {

  /** Construct the sequence. */
  public A246623() {
    super(0, n -> RookWalkCounts.count(Math.toIntExact(n), Math.toIntExact(n), false));
  }
}
