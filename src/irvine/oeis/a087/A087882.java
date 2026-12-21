package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A087882 a(n) = Prime[Abs[n-Prime[n-1]]] + PrimePi[ n- PrimePi[n-2]].
 * @author Sean A. Irvine
 */
public class A087882 extends AbstractSequence {

  private long mN = 3;

  /** Construct the sequence. */
  public A087882() {
    super(4);
  }

  @Override
  public Z next() {
    return Functions.PRIME.z(Math.abs(++mN - Functions.PRIME.l(mN - 1))).add(Functions.PRIME_PI.z(mN - Functions.PRIME_PI.l(mN - 2)));
  }
}
