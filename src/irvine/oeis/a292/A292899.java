package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A292899 a(n) = B(n,1)*(n+1)# where B(n,x) are the Bernoulli polynomials and n# are the primorial numbers A034386.
 * @author Gregory Morse
 */
public class A292899 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final Q value = ++mN == 1 ? Q.HALF : Functions.BERNOULLI.q(mN);
    return value.multiply(Functions.PRIMORIAL.z(mN + 1)).toZ();
  }
}
