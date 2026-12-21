package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A331374 Decimal expansion of Sum_{p prime} 1/(2^(p^2) - 1).
 * @author Gregory Morse
 */
public class A331374 extends RapidRationalSum {

  /** Construct the sequence. */
  public A331374() {
    super(-1, 1, 1, k -> new Q(1, Z.ONE.shiftLeft(Functions.PRIME.z(k).square().longValueExact()).subtract(1)));
  }
}
