package irvine.oeis.a111;

import irvine.oeis.a109.A109626;
import irvine.oeis.triangle.ArraySelector;

/**
 * A111608 Sixth column of A109626.
 * @author Gregory Morse
 */
public class A111608 extends ArraySelector {

  /** Construct the sequence. */
  public A111608() {
    super(1, new A109626(), 1, n -> new int[] {n, 7});
  }
}
