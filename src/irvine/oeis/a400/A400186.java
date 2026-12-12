package irvine.oeis.a400;

import irvine.oeis.a396.GlinskiQueenSpiral;

/**
 * A400186 Walk along the hexagonal spiral, with its cells numbered starting at 0, as in A395362. Three players, Black, Cyan, and Red, take turns. When it is Black's turn, he places a (Glinski) queen at the smallest unoccupied cell not attacked by an existing Cyan or Red queen; when it is Cyan's turn, he places a queen at the smallest unoccupied cell not attacked by an existing Black or Red queen, and when it is Red's turn, he places a queen at the smallest unoccupied cell not attacked by an existing Black or Cyan queen. Sequence lists cells occupied by Black queens.
 * @author Gregory Morse
 */
public class A400186 extends GlinskiQueenSpiral {

  /** Construct the sequence. */
  public A400186() {
    super(3, 0);
  }
}
