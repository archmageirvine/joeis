package irvine.oeis.a324;

import java.util.function.LongPredicate;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A324826 Number of divisors d of n such that A323243(d) is either 0 or 1 (mod 4).
 * @author Gregory Morse
 */
public class A324826 extends DivisorFoldSequence {

  // A156552: skip the zero runs between successive prime indices.
  static Z encode(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z res = Z.ZERO;
    int pos = 0;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      res = res.add(Z.ONE.shiftLeft(e).subtract(1).shiftLeft(Functions.PRIME_PI.i(p) - 1 + pos));
      pos += e;
    }
    return res;
  }

  private A324826(final DirectSequence s, final int modulus, final LongPredicate test) {
    super(1, Z.ZERO, Z::add, (n, d) -> test.test(s.a(d).mod(modulus)) ? Z.ONE : Z.ZERO);
  }

  protected A324826(final int modulus, final LongPredicate test) {
    this(new CachedSequence(1, d -> d.isOne() ? Z.ZERO : Functions.SIGMA1.z(encode(d))), modulus, test);
  }

  /** Construct the sequence. */
  public A324826() {
    this(4, r -> r < 2);
  }
}
