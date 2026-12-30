package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A367082
 * @author Gregory Morse
 */
public class A367082 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A367082() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z a = Functions.RAD.z(i);
    final Z b = Functions.RAD.z(j);
    return multiple(a.equals(b) ? firstMissingPrime(a) : Functions.GPF.z(a.multiply(b).divide(a.gcd(b).square())));
  }
}
