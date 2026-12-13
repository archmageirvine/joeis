package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252909 Number of (n+2)X(5+2) 0..3 arrays with every consecutive three elements in every row and column having exactly 2 distinct values, in every diagonal 1 or 2 distinct values, in every antidiagonal 2 or 3 distinct values, and new values 0 upwards introduced in row major order.
 * @author Gregory Morse
 */
public class A252909 extends ArraySelector {

  /** Construct the sequence. */
  public A252909() {
    super(1, new TripleColorOrbitArray(4, Colors.TWO, Colors.TWO, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE), 1, n -> new int[] {n, 5});
  }
}
