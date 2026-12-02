package irvine.oeis.a180;

import irvine.oeis.SlopeBoundedWalkArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A180909 Number of sequences of n integers p(i) i=0..n-1 with 0&lt;=p(i)&lt;=4*i and -4&lt;p(i)-p(i-1)&lt;=4.
 * @author Gregory Morse
 */
public class A180909 extends ArraySelector {

  /** Construct the sequence. */
  public A180909() {
    super(1, new SlopeBoundedWalkArray(true), 1, n -> new int[] {n, 4});
  }
}
