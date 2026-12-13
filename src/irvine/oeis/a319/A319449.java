package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A319449 Sum of the norm of divisors of n over Eisenstein integers, with associated divisors counted only once.
 * @author Gregory Morse
 */
public class A319449 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A319449() {
    super(1, (p, e) -> {
      final Z norm = p.mod(3) == 2 ? p.square() : p;
      final long exponent = p.equals(Z.THREE) ? 2L * e : e;
      final Z sum = norm.pow(exponent + 1).subtract(1).divide(norm.subtract(1));
      return p.mod(3) == 1 ? sum.square() : sum;
    });
  }
}
