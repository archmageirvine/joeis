package irvine.oeis.a396;

import irvine.oeis.ComplementSequence;
import irvine.oeis.UnionSequence;

/**
 * A396296 Walk along the hexagonal spiral, with its cells numbered starting at 0, as in A395362. Two players, Black and Red, take turns. When it is Black's turn, he places a (Glinski) queen at the smallest unoccupied cell not attacked by an existing Red queen, and when it is Red's turn, she places a queen at the smallest unoccupied cell not attacked by an existing Black queen. Sequence lists cells not occupied by a queen of either color.
 * @author Gregory Morse
 */
public class A396296 extends ComplementSequence {

  /** Construct the sequence. */
  public A396296() {
    super(0, new UnionSequence(new A396294(), new A396295()));
  }
}
