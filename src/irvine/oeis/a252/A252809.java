package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252809 Number of (n+2) X (6+2) 0..4 arrays with every consecutive three elements in every row and column not having exactly two distinct values, and in every diagonal and antidiagonal having exactly two distinct values, and new values 0 upwards introduced in row major order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252809 extends ArraySelector {

  /** Construct the sequence. */
  public A252809() {
    super(1, new TripleColorOrbitArray(5, Colors.ONE_OR_THREE, Colors.ONE_OR_THREE, Colors.TWO, Colors.TWO), 1, n -> new int[] {n, 6});
  }
}
