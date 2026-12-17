package irvine.oeis.a218;

import irvine.oeis.array.NeighborhoodMinima;
import irvine.oeis.triangle.ArraySelector;

/**
 * A218519 Number of n X 5 arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..3 n X 5 array.
 * @author Gregory Morse
 */
public class A218519 extends ArraySelector {

  /** Construct the sequence. */
  public A218519() {
    super(1, new NeighborhoodMinima(3, false, false, true), 1, 1, n -> new int[] {n, 5}, true);
  }
}
