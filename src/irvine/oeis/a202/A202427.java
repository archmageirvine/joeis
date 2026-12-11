package irvine.oeis.a202;

import irvine.oeis.BinaryPairAvoidanceArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202427 Number of (n+2)X(n+2) binary arrays avoiding patterns 000 and 001 in rows, columns and nw-to-se diagonals.
 * @author Gregory Morse
 */
public class A202427 extends ArraySelector {

  /** Construct the sequence. */
  public A202427() {
    super(1, new BinaryPairAvoidanceArray(1, true), 1, n -> new int[] {n, n});
  }
}
