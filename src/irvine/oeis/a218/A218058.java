package irvine.oeis.a218;

import irvine.oeis.array.NeighborhoodMinima;
import irvine.oeis.triangle.ArraySelector;

/**
 * A218058 Number of n X n arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..1 n X n array.
 * @author Gregory Morse
 */
public class A218058 extends ArraySelector {

  /** Construct the sequence. */
  public A218058() {
    super(1, new NeighborhoodMinima(1, false, false, true), 1, 1, n -> new int[] {n, n}, true);
  }
}
