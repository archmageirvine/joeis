package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.JacobsthalRepresentations;

/**
 * A372288 Array read by upward antidiagonals: A(n, k) = A265745(A372282(n, k)), n,k &gt;= 1, where A265745(n) is the sum of digits in "Jacobsthal greedy base".
 * @author Gregory Morse
 */
public class A372288 extends Sequence1 {

  private final A372282 mSource = new A372282();

  @Override
  public Z next() {
    return JacobsthalRepresentations.greedy(mSource.next(), 1);
  }
}
