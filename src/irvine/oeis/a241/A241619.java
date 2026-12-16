package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;

/**
 * A241619 T(n,k)=Number of length n+2 0..k arrays with no consecutive three elements summing to more than k.
 * @author Gregory Morse
 */
public class A241619 extends BoundedWindowSumArray {

  /** Construct the sequence. */
  public A241619() {
    super(3, 1);
  }
}
