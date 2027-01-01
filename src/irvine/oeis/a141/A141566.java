package irvine.oeis.a141;

import java.util.function.LongFunction;

import irvine.factor.util.FactorUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141566 Primes and exponents in the prime number decomposition of n replaced by primes at these positions.
 * @author Gregory Morse
 */
public class A141566 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param map replacement for each visible integer
   */
  protected A141566(final LongFunction<Z> map) {
    super(1, n -> n == 1 ? map.apply(1) : FactorUtils.iterate(n, Z.ONE,
      (v, p, e) -> v.multiply(map.apply(p.longValueExact()).pow(e == 1 ? 1 : map.apply(e).intValueExact()))));
  }

  /** Construct the sequence. */
  public A141566() {
    this(Functions.PRIME::z);
  }
}
