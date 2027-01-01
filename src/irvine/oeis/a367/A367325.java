package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A367325 Decimal expansion of Sum_{k&gt;=1} sigma(k)/(2^k-1), where sigma(k) is the sum of divisors of k (A000203).
 * @author Gregory Morse
 */
public class A367325 extends RapidRationalSum {

  /** Construct the sequence. */
  public A367325() {
    super(1, 1, -1,
      k -> new Q(Functions.SIGMA1.z(k), Z.ONE.shiftLeft(k).subtract(1)));
  }
}
