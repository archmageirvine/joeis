package irvine.oeis.a180;

import irvine.oeis.SlopeBoundedWalkArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A180903 Number of sequences of n integers p(i) i=0..n-1 with 0&lt;=p(i)&lt;=7*i and |p(i)-p(i-1)|&lt;=7.
 * @author Gregory Morse
 */
public class A180903 extends ArraySelector {

  /** Construct the sequence. */
  public A180903() {
    super(1, new SlopeBoundedWalkArray(false), 1, n -> new int[] {n, 7});
  }
}
