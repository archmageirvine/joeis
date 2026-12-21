package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A339764 Decimal expansion of Varona's constant = Sum_{k &gt;= 1} prime(k)/2^(k + k!).
 * @author Gregory Morse
 */
public class A339764 extends RapidRationalSum {

  /** Construct the sequence. */
  public A339764() {
    super(0, 1, 2, k -> new Q(Functions.PRIME.z(k), Z.ONE.shiftLeft(k + Functions.FACTORIAL.l(k))));
  }
}
