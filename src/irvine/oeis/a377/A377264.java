package irvine.oeis.a377;

import irvine.oeis.a006.A006720;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A377264 Consider the recurrence d(k) = (d(k-3)*d(k-2) + 1)/(d(k-5)*d(k-4)*d(k-3)^2*d(k-2)^2*d(k-1)), with d(0..4) = {1,1,1,2,1}. a(n) = numerator(d(2*n+1)).
 * @author Gregory Morse
 */
public class A377264 extends PairTransformSequence {

  /** Construct the sequence. */
  public A377264() {
    super(0, new A006720().skip(1), new A006720().skip(3), (n, u, v) -> u.multiply(v));
  }
}
