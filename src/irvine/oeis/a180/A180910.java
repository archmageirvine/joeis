package irvine.oeis.a180;

import irvine.oeis.SlopeBoundedWalkArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A180910 Number of sequences of n integers p(i) i=0..n-1 with 0&lt;=p(i)&lt;=5*i and -5&lt;p(i)-p(i-1)&lt;=5.
 * @author Gregory Morse
 */
public class A180910 extends ArraySelector {

  /** Construct the sequence. */
  public A180910() {
    super(1, new SlopeBoundedWalkArray(true), 1, n -> new int[] {n, 5});
  }
}
