package irvine.oeis.a396;

import irvine.oeis.GreedyBitConflictSequence;

/**
 * A396718 The ones in the binary expansion of a(n) are forbidden in A394166(n).
 * @author Gregory Morse
 */
public class A396718 extends GreedyBitConflictSequence {

  /** Construct the sequence. */
  public A396718() {
    super(Rule.KNIGHT_FORBIDDEN);
  }
}
