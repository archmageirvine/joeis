package irvine.oeis.a354;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A354469 Write n in primorial base, then replace each nonzero digit d of radix p with p-d.
 * @author Gregory Morse
 */
public class A354469 extends LambdaSequence {

  /** Construct the sequence. */
  public A354469() {
    super(0, A354469::entry);
  }

  private static Z entry(final long n) {
    final List<Z> d = new ArrayList<>(PrimorialDigits.digits(Z.valueOf(n)));
    for (int k = 0; k < d.size(); ++k) {
      if (!d.get(k).isZero()) {
        d.set(k, Functions.PRIME.z(d.size() - k).subtract(d.get(k)));
      }
    }
    return PrimorialDigits.value(d);
  }
}
