package irvine.oeis.a089;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A089223 a(n) = floor(Product_{i=1..n} log(prime(i+1))/log(i+1)).
 * @author Gregory Morse
 */
public class A089223 extends Sequence1 {

  private long mN = 1;
  private CR mValue = CR.ONE;

  @Override
  public Z next() {
    ++mN;
    mValue = mValue.multiply(CR.valueOf(Functions.PRIME.z(mN)).log().divide(CR.valueOf(mN).log()));
    return mValue.floor();
  }
}
