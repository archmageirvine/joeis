package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.JacobsthalRepresentations;

/**
 * A372561 Array read by upward antidiagonals: A(n, k) = A265745(A372560(n, k)) for n &gt; 1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A372561 extends Sequence1 {

  private final A372560 mSource = new A372560();

  @Override
  public Z next() {
    return JacobsthalRepresentations.greedy(mSource.next(), 1);
  }
}
