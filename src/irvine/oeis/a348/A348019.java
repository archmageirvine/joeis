package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A348019 Decimal expansion of Sum_{k&gt;=1} prime(k)/10^(2^k).
 * @author Gregory Morse
 */
public class A348019 extends RapidRationalSum {

  /** Construct the sequence. */
  public A348019() {
    super(-1, 1, 1, k -> new Q(Functions.PRIME.z(k), Z.TEN.pow(1L << k)));
  }
}
