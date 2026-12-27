package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A380387 Decimal expansion of Sum_{n&gt;=1} lambda(n)/2^n where lambda is the Liouville function (A008836).
 * @author Gregory Morse
 */
public class A380387 extends RapidRationalSum {

  /** Construct the sequence. */
  public A380387() {
    super(0, 1, 1, k -> new Q(Functions.LIOUVILLE_LAMBDA.z(k), Z.ONE.shiftLeft(k)));
  }
}
