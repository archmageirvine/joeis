package irvine.oeis.a111;

import irvine.oeis.a109.A109626;
import irvine.oeis.triangle.ArraySelector;

/**
 * A111618 First lower diagonal of A109626.
 * @author Gregory Morse
 */
public class A111618 extends ArraySelector {

  /** Construct the sequence. */
  public A111618() {
    super(2, new A109626(), 1, n -> new int[] {n, n - 1});
  }
}
