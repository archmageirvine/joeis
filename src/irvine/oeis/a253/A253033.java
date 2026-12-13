package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253033 Number of (n+2)X(5+2) 0..2 arrays with every consecutive three elements in every row and column having exactly two distinct values, and new values 0 upwards introduced in row major order.
 * @author Gregory Morse
 */
public class A253033 extends ArraySelector {

  /** Construct the sequence. */
  public A253033() {
    super(1, new TripleColorOrbitArray(3, Colors.TWO, Colors.TWO, Colors.ANY, Colors.ANY), 1, n -> new int[] {n, 5});
  }
}
