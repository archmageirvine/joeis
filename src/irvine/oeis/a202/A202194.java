package irvine.oeis.a202;

import irvine.oeis.triangle.ArraySelector;

/**
 * A202194 Number of (n+2)X(n+2) binary arrays avoiding patterns 001 and 101 in rows and columns.
 * @author Gregory Morse
 */
public class A202194 extends ArraySelector {

  /** Construct the sequence. */
  public A202194() {
    super(1, new A202202(), 3, n -> new int[] {n + 2, n + 2});
  }
}
