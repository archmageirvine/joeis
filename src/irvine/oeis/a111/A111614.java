package irvine.oeis.a111;

import irvine.oeis.a109.A109626;
import irvine.oeis.triangle.ArraySelector;

/**
 * A111614 First upper diagonal of array in A109626.
 * @author Gregory Morse
 */
public class A111614 extends ArraySelector {

  /** Construct the sequence. */
  public A111614() {
    super(1, new A109626(), 1, n -> new int[] {n, n + 1});
  }
}
