package irvine.oeis.a111;

import irvine.oeis.a109.A109626;
import irvine.oeis.triangle.ArraySelector;

/**
 * A111615 Third upper diagonal of the array in A109626.
 * @author Gregory Morse
 */
public class A111615 extends ArraySelector {

  /** Construct the sequence. */
  public A111615() {
    super(1, new A109626(), 1, n -> new int[] {n, n + 3});
  }
}
