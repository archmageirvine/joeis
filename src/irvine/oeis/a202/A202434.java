package irvine.oeis.a202;

import irvine.oeis.BinaryPairAvoidanceArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202434 Number of (n+2) X 9 binary arrays avoiding patterns 000 and 001 in rows, columns and nw-to-se diagonals.
 * @author Gregory Morse
 */
public class A202434 extends ArraySelector {

  /** Construct the sequence. */
  public A202434() {
    super(1, new BinaryPairAvoidanceArray(1, true), 1, n -> new int[] {n, 7});
  }
}
