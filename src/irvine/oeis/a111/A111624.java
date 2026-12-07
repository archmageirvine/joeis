package irvine.oeis.a111;

import irvine.oeis.a109.A109626;
import irvine.oeis.triangle.ArraySelector;

/**
 * A111624 Second lower diagonal of A109626.
 * @author Gregory Morse
 */
public class A111624 extends ArraySelector {

  /** Construct the sequence. */
  public A111624() {
    super(3, new A109626(), 1, n -> new int[] {n, n - 2});
  }
}
