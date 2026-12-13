package irvine.oeis.a396;

import irvine.oeis.GlinskiQueenSpiral;

/**
 * A396294 Walk along the hexagonal spiral, with its cells numbered starting at 0, as in A395362. Two players, Black and Red, take turns. When it is Black's turn, he places a (Glinski) queen at the smallest unoccupied cell not attacked by an existing Red queen, and when it is Red's turn, she places a queen at the smallest unoccupied cell not attacked by an existing Black queen. Sequence lists cells occupied by Black queens.
 * @author Gregory Morse
 */
public class A396294 extends GlinskiQueenSpiral {

  /** Construct the sequence. */
  public A396294() {
    super(2, 0);
  }
}
