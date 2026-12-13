package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252854 Number of (n+2) X (1+2) 0..2 arrays with every consecutive three elements in every row, column, diagonal and antidiagonal having exactly two distinct values, and new values 0 upwards introduced in row major order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252854 extends ArraySelector {

  /** Construct the sequence. */
  public A252854() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO, Colors.TWO, Colors.TWO, Colors.TWO), 1, n -> new int[] {n, 1});
  }
}
