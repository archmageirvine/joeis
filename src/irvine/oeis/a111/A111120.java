package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A111120 Decimal expansion of sum_{k=1..inf} 1/2^(prime(k)-k).
 * @author Gregory Morse
 */
public class A111120 extends RapidRationalSum {

  /** Construct the sequence. */
  public A111120() {
    super(1, 1, 2,
      k -> new Q(1, Z.ONE.shiftLeft(Functions.PRIME.i(k) - k)));
  }
}
