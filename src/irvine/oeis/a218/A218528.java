package irvine.oeis.a218;

import irvine.oeis.array.NeighborhoodMinima;
import irvine.oeis.triangle.ArraySelector;

/**
 * A218528 Number of 7Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..3 7Xn array.
 * @author Gregory Morse
 */
public class A218528 extends ArraySelector {

  /** Construct the sequence. */
  public A218528() {
    super(1, new NeighborhoodMinima(3, false, false, true), 1, 1, n -> new int[] {7, n}, true);
  }
}
