package irvine.oeis.a328;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A328616 Number of digits in primorial base expansion of n that are maximal possible in their positions.
 * @author Gregory Morse
 */
public class A328616 extends LambdaSequence {

  /** Construct the sequence. */
  public A328616() {
    super(0, A328616::entry);
  }

  private static Z entry(final long n) {
    final List<Z> d = PrimorialDigits.digits(Z.valueOf(n));
    long count = 0;
    for (int k = 0; k < d.size(); ++k) {
      if (d.get(k).longValueExact() + 1 == Functions.PRIME.l(d.size() - k)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
