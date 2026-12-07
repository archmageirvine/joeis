package irvine.oeis.a180;

import irvine.oeis.SlopeBoundedWalkArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A180908 Number of sequences of n integers p(i) i=0..n-1 with 0&lt;=p(i)&lt;=3*i and -3&lt;p(i)-p(i-1)&lt;=3.
 * @author Gregory Morse
 */
public class A180908 extends ArraySelector {

  /** Construct the sequence. */
  public A180908() {
    super(1, new SlopeBoundedWalkArray(true), 1, n -> new int[] {n, 3});
  }
}
