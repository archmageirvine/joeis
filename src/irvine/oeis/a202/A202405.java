package irvine.oeis.a202;

import irvine.oeis.BinaryPairAvoidanceArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202405 Number of (n+2)X9 binary arrays avoiding patterns 000 and 010 in rows and columns.
 * @author Gregory Morse
 */
public class A202405 extends ArraySelector {

  /** Construct the sequence. */
  public A202405() {
    super(1, new BinaryPairAvoidanceArray(2, false), 1, n -> new int[] {n, 7});
  }
}
