package irvine.oeis.a255;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A255367 a(n) = r^(p-2) mod p, where p is the n-th prime and r is the least positive primitive root of p.
 * @author Gregory Morse
 */
public class A255367 extends LambdaSequence {

  /** Construct the sequence. */
  public A255367() {
    super(1, n -> inverse(Functions.PRIME.l(n)));
  }

  private static Z inverse(final long p) {
    return Z.valueOf(LongUtils.modInverse(Functions.LEAST_PRIMITIVE_ROOT.l(p), p));
  }
}
