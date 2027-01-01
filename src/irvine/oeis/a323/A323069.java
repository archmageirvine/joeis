package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A323069 Number of divisors d of n such that A049820(d) &gt; 1 and A049820(d) is also a divisor of n.
 * @author Gregory Morse
 */
public class A323069 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A323069() {
    super(1, Z.ZERO, Z::add, (n, d) -> {
      final Z t = d.subtract(Functions.SIGMA0.z(d));
      return t.compareTo(Z.ONE) > 0 && n.mod(t).isZero() ? Z.ONE : Z.ZERO;
    });
  }
}
