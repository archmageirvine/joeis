package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A333182 Decimal expansion of Sum_{k&gt;=1} mu(k)^2 / 2^k.
 * @author Gregory Morse
 */
public class A333182 extends RapidRationalSum {

  /** Construct the sequence. */
  public A333182() {
    super(0, 1, -1, k -> new Q(Functions.MOBIUS.z(k).square(), Z.ONE.shiftLeft(k)));
  }
}
