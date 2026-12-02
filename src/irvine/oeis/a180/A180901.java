package irvine.oeis.a180;

import irvine.oeis.SlopeBoundedWalkArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A180901 Number of sequences of n integers p(i) i=0..n-1 with 0&lt;=p(i)&lt;=5*i and |p(i)-p(i-1)|&lt;=5.
 * @author Gregory Morse
 */
public class A180901 extends ArraySelector {

  /** Construct the sequence. */
  public A180901() {
    super(1, new SlopeBoundedWalkArray(false), 1, n -> new int[] {n, 5});
  }
}
