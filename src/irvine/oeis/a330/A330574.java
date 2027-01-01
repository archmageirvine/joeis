package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a004.A004018;

/**
 * A330574 a(n) = r_2(n)^2*d(n+1), where r_2 = A004018, d = A000005.
 * @author Gregory Morse
 */
public class A330574 extends Sequence0 {

  private final A004018 mTheta = new A004018();
  private long mN = 0;

  @Override
  public Z next() {
    return mTheta.next().square().multiply(Functions.SIGMA0.z(++mN));
  }
}
