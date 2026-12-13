package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252845 Number of (1+2)X(n+2) 0..3 arrays with every consecutive three elements in every row and diagonal having one or two distinct values, and in every column and antidiagonal having two or three distinct values, and new values 0 upwards introduced in row major order.
 * @author Gregory Morse
 */
public class A252845 extends ArraySelector {

  /** Construct the sequence. */
  public A252845() {
    super(1, new TripleColorOrbitArray(4, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE), 1, n -> new int[] {1, n});
  }
}
