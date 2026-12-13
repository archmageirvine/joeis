package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252694 Number of (n+2) X (7+2) 0..3 arrays with every consecutive three elements in every row and column having exactly two distinct values, and in every diagonal and antidiagonal not having exactly two distinct values, and new values 0 upwards introduced in row major order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A252694 extends ArraySelector {

  /** Construct the sequence. */
  public A252694() {
    super(1, new TripleColorOrbitArray(4, Colors.TWO, Colors.TWO, Colors.ONE_OR_THREE, Colors.ONE_OR_THREE), 1, n -> new int[] {n, 7});
  }
}
