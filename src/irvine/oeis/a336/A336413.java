package irvine.oeis.a336;

import irvine.math.lattice.Lattices;

/**
 * A336413 Squares visited by a chess rook moving on a square-spiral numbered board where the rook moves to the closest unvisited square containing a prime number. In case of a tie it chooses the square with the smallest prime number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A336413 extends A336402 {

  /** Construct the sequence. */
  public A336413() {
    super(Lattices.Z2);
  }
}
