package irvine.oeis.a119;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A119862 Smallest number not yet used that is either a divisor or multiple of both n and a(n-1).
 * @author Gregory Morse
 */
public class A119862 extends LeastUnusedMultipleSequence {

  private long mN = 1;

  /** Construct the sequence. */
  public A119862() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z n = Z.valueOf(++mN);
    for (final Z d : Jaguar.factor(n.gcd(j)).divisorsSorted()) {
      if (!used(d)) {
        return d;
      }
    }
    return multiple(j.lcm(n));
  }
}
