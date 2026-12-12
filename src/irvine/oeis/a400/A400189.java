package irvine.oeis.a400;

import irvine.oeis.ComplementSequence;
import irvine.oeis.UnionSequence;

/**
 * A400189 Walk along the hexagonal spiral, with its cells numbered starting at 0, as in A395362. Three players, Black, Cyan, and Red, take turns. When it is Black's's turn, he places a (Glinski) queen at the smallest unoccupied cell not attacked by an existing Cyan or Red queen; when it is Cyan's turn, he places a queen at the smallest unoccupied cell not attacked by an existing Black or Red queen, and when it is Red's turn, he places a queen at the smallest unoccupied cell not attacked by an existing Black or Cyan queen. Sequence lists the unoccupied cells.
 * @author Gregory Morse
 */
public class A400189 extends ComplementSequence {

  /** Construct the sequence. */
  public A400189() {
    super(0, new UnionSequence(new A400186(), new A400187(), new A400188()));
  }
}
