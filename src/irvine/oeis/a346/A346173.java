package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A346173 Decimal expansion of Sum_{k&gt;=1} prime(k)/2^prime(k).
 * @author Gregory Morse
 */
public class A346173 extends RapidRationalSum {

  /** Construct the sequence. */
  public A346173() {
    super(1, 1, 2, k -> new Q(Functions.PRIME.z(k), Z.ONE.shiftLeft(Functions.PRIME.l(k))));
  }
}
