package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A206033 a(1) =1; for n&gt;=1: a(n) = product of numbers k &lt;= sigma(n) such that k is not equal to sigma(d) for any divisor d of n where sigma = A000203.
 * @author Gregory Morse
 */
public class A206033 extends Sequence1 {

  private final A206031 mProduct = new A206031();
  private long mN;

  @Override
  public Z next() {
    return Functions.FACTORIAL.z(Functions.SIGMA1.z(++mN)).divide(mProduct.next());
  }
}
