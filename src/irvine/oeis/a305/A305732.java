package irvine.oeis.a305;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a181.A181819;

/**
 * A305732 Heinz numbers of reducible integer partitions. Numbers n &gt; 1 that are prime or whose prime indices are relatively prime and such that A181819(n) is already in the sequence.
 * @author Gregory Morse
 */
public class A305732 extends FilterNumberSequence {

  private static boolean reducible(final long n) {
    Z k = Z.valueOf(n);
    while (!k.isOne()) {
      if (k.isProbablePrime()) {
        return true;
      }
      Z g = Z.ZERO;
      for (final Z p : Jaguar.factor(k).toZArray()) {
        g = g.gcd(Functions.PRIME_PI.z(p));
      }
      if (!g.isOne()) {
        return false;
      }
      k = new A181819().a(k);
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param reducible select reducible rather than irreducible partitions
   */
  protected A305732(final boolean reducible) {
    super(1, 1, n -> reducible(n) == reducible);
  }

  /** Construct the sequence. */
  public A305732() {
    this(true);
  }
}
