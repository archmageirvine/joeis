package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A342495 Number of compositions of n with constant (equal) first quotients.
 * @author Gregory Morse
 */
public class A342495 extends Sequence0 {

  private final A342496 mPartitions = new A342496();
  private long mN = -1;

  @Override
  public Z next() {
    final Z count = mPartitions.next();
    return ++mN == 0 ? count : count.multiply2().subtract(Functions.SIGMA0.z(mN));
  }
}
