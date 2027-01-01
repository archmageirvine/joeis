package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A271381 Number of ordered ways to write n as u^2 + v^2 + x^3 + y^3, where u, v, x, y are nonnegative integers with 2 | u*v, u &lt;= v and x &lt;= y.
 * @author Gregory Morse
 */
public class A271381 extends Sequence0 {

  private final Sequence mAll = new SymmetricSumRepresentations(0, Z::square, k -> k.pow(3));
  private final Sequence mOdd = new SymmetricSumRepresentations(0, k -> k.multiply2().add(1).square(), k -> k.pow(3));

  @Override
  public Z next() {
    return mAll.next().subtract(mOdd.next());
  }
}
