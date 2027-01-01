package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A335765 Decimal expansion of Sum_{k&gt;=1} 1/2^(k-omega(k)) where omega(k) is the number of distinct primes dividing k (A001221).
 * @author Gregory Morse
 */
public class A335765 extends RapidRationalSum {

  /** Construct the sequence. */
  public A335765() {
    super(1, 1, -1,
      k -> new Q(1, Z.ONE.shiftLeft(k - Functions.OMEGA.i(k))));
  }
}
