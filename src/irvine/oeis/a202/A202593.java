package irvine.oeis.a202;

import irvine.oeis.BinaryPairAvoidanceArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202593 Number of (n+2)X(n+2) binary arrays avoiding patterns 001 and 000 in rows and columns.
 * @author Gregory Morse
 */
public class A202593 extends ArraySelector {

  /** Construct the sequence. */
  public A202593() {
    super(1, new BinaryPairAvoidanceArray(1, false), 1, n -> new int[] {n, n});
  }
}
