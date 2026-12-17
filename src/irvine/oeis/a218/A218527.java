package irvine.oeis.a218;

import irvine.oeis.array.NeighborhoodMinima;
import irvine.oeis.triangle.ArraySelector;

/**
 * A218527 Number of 6Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..3 6Xn array.
 * @author Gregory Morse
 */
public class A218527 extends ArraySelector {

  /** Construct the sequence. */
  public A218527() {
    super(1, new NeighborhoodMinima(3, false, false, true), 1, 1, n -> new int[] {6, n}, true);
  }
}
