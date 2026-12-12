package irvine.oeis.a202;

import irvine.oeis.BinaryPairAvoidanceArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202491 Number of (n+2)X9 binary arrays avoiding patterns 000 and 010 in rows, columns and nw-to-se diagonals.
 * @author Gregory Morse
 */
public class A202491 extends ArraySelector {

  /** Construct the sequence. */
  public A202491() {
    super(1, new BinaryPairAvoidanceArray(2, true), 1, n -> new int[] {n, 7});
  }
}
