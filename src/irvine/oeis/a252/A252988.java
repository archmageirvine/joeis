package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252988 Number of (n+2)X(2+2) 0..2 arrays with every consecutive three elements in every row and column having exactly 2 distinct values, in every diagonal 1 or 2 distinct values, in every antidiagonal 2 or 3 distinct values, and new values 0 upwards introduced in row major order.
 * @author Gregory Morse
 */
public class A252988 extends ArraySelector {

  /** Construct the sequence. */
  public A252988() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO, Colors.TWO, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE), 1, n -> new int[] {n, 2});
  }
}
