package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a240.A240667;

/**
 * A241479 GCD of the solutions x of sigma(x) = sigma(n), where sigma(n) = A000203(n) = sum of divisors of n.
 * @author Gregory Morse
 */
public class A241479 extends Sequence1 {

  private final A240667 mGcd = new A240667();
  private long mN;

  @Override
  public Z next() {
    return mGcd.a(Functions.SIGMA1.z(++mN));
  }
}
