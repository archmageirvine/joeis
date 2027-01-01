package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A256936 Decimal expansion of Sum_{k&gt;=1} phi(k)/2^k, where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A256936 extends RapidRationalSum {

  /** Construct the sequence. */
  public A256936() {
    super(1, 1, -1,
      k -> new Q(Functions.PHI.z(k), Z.ONE.shiftLeft(k)));
  }
}
