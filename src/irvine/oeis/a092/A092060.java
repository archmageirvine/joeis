package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A092060 Primes not in A092058.
 * @author Gregory Morse
 */
public class A092060 extends FilterSequence {

  /** Construct the sequence. */
  public A092060() {
    super(0, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && (!Functions.PRIME.z(n).square().multiply(2).subtract(1).isProbablePrime()));
  }
}
