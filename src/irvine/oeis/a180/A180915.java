package irvine.oeis.a180;

import irvine.oeis.SlopeBoundedWalkArray;

/**
 * A180915 T(n,k)=number of sequences of n integers p(i) i=0..n-1 0&lt;=p(i)&lt;=k*i and -k&lt;p(i+1)-p(i)&lt;=k.
 * @author Gregory Morse
 */
public class A180915 extends SlopeBoundedWalkArray {

  /** Construct the sequence. */
  public A180915() {
    super(true);
  }
}
