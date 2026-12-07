package irvine.oeis.a180;

import irvine.oeis.SlopeBoundedWalkArray;

/**
 * A180906 T(n,k)=number of sequences of n integers p(i) i=0..n-1 0&lt;=p(i)&lt;=k*i and |p(i+1)-p(i)|&lt;=k.
 * @author Gregory Morse
 */
public class A180906 extends SlopeBoundedWalkArray {

  /** Construct the sequence. */
  public A180906() {
    super(false);
  }
}
