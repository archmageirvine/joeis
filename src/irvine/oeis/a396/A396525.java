package irvine.oeis.a396;

import irvine.oeis.GlinskiQueenSpiral;

/**
 * A396525 Walk along the hexagonal spiral, with its cells numbered starting at 0, as in A395362. Place a (Glinski) queen at each unoccupied cell not attacked by an existing queen. Sequence lists cells occupied by queens.
 * @author Gregory Morse
 */
public class A396525 extends GlinskiQueenSpiral {

  /** Construct the sequence. */
  public A396525() {
    super(1, 0);
  }
}
