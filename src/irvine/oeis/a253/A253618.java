package irvine.oeis.a253;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253618 Number of (3+2)X(n+2) 0..2 arrays with every consecutive three elements in every row and diagonal having one or two distinct values, and in every column and antidiagonal having two or three distinct values, and new values 0 upwards introduced in row major order.
 * @author Gregory Morse
 */
public class A253618 extends ArraySelector {

  /** Construct the sequence. */
  public A253618() {
    super(1, new TripleColorOrbitArray(3, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE, Colors.ONE_OR_TWO, Colors.TWO_OR_THREE), 1, n -> new int[] {3, n});
  }
}
