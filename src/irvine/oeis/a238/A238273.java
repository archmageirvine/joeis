package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A238273 Decimal expansion of the Sum_{n&gt;=1} mu(n)/n^n where mu is the Moebius function.
 * @author Gregory Morse
 */
public class A238273 extends RapidRationalSum {

  /** Construct the sequence. */
  public A238273() {
    super(0, 1, -1,
      k -> new Q(Functions.MOEBIUS.z(k), Z.valueOf(k).pow(k)));
  }
}
