package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A367082 a(1) = 1, a(2) = 2. Thereafter a(n) is the least novel multiple of the greatest prime which divides precisely one of a(n-1), a(n-2) but not the other. If no such prime exists a(n) is the least novel multiple of the smallest prime dividing neither a(n-1) nor a(n-2).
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
