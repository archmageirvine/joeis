package irvine.oeis.a217;

import irvine.oeis.array.NeighborhoodMinima;
import irvine.oeis.triangle.ArraySelector;

/**
 * A217957 Number of n X n arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..2 n X n array.
 * @author Gregory Morse
 */
public class A217957 extends ArraySelector {

  /** Construct the sequence. */
  public A217957() {
    super(1, new NeighborhoodMinima(2, false, false, true), 1, 1, n -> new int[] {n, n}, true);
  }
}
