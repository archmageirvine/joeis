package irvine.oeis.a111;

import irvine.oeis.a109.A109626;
import irvine.oeis.triangle.ArraySelector;

/**
 * A111611 Tenth column of A109626.
 * @author Gregory Morse
 */
public class A111611 extends ArraySelector {

  /** Construct the sequence. */
  public A111611() {
    super(1, new A109626(), 1, n -> new int[] {n, 11});
  }
}
