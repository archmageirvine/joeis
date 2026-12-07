package irvine.oeis.a361;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a360.A360519;

/**
 * A361111 The binary expansion of a(n) specifies which primes divide A360519(n).
 * @author Gregory Morse
 */
public class A361111 extends AbstractSequence {

  /** Construct the sequence. */
  public A361111() {
    super(1);
  }

  private final Sequence mA = new A360519();
  @Override
  public Z next() {
    Z mask = Z.ZERO;
    for (final Z p : Jaguar.factor(mA.next()).toZArray()) {
      mask = mask.setBit(Functions.PRIME_PI.i(p) - 1);
    }
    return mask;
  }
}
