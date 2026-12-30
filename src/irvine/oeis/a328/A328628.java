package irvine.oeis.a328;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimorialDigits;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328628 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(A328624(i)) = A046523(A328624(j)) for all i, j.
 * @author Gregory Morse
 */
public class A328628 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328628() {
    super(0, new SimpleTransformSequence(0, new A328625(), n -> signature(n, false)));
  }

  // The nonzero primorial digits are the prime exponents after expansion.
  static Z signature(final Z n, final boolean distinct) {
    final int[] digits = PrimorialDigits.digits(n).stream().filter(d -> !d.isZero()).mapToInt(Z::intValueExact).sorted().toArray();
    return FactorUtils.signatureToZ(distinct ? Arrays.stream(digits).distinct().toArray() : digits);
  }
}
