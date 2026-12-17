package irvine.oeis.a209;

import irvine.oeis.triangle.ArraySelector;

/**
 * A209551 1/4 the number of (n+1)X7 0..3 arrays with every 2X2 subblock having exactly two distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209551 extends ArraySelector {

  /** Construct the sequence. */
  public A209551() {
    super(1, new A209553(), 1, n -> new int[] {n + 1, 7});
  }
}
