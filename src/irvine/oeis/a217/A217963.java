package irvine.oeis.a217;

import irvine.oeis.array.NeighborhoodMinima;
import irvine.oeis.triangle.ArraySelector;

/**
 * A217963 Number of nX7 arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..2 nX7 array.
 * @author Gregory Morse
 */
public class A217963 extends ArraySelector {

  /** Construct the sequence. */
  public A217963() {
    super(1, new NeighborhoodMinima(2, false, false, true), 1, 1, n -> new int[] {n, 7}, true);
  }
}
