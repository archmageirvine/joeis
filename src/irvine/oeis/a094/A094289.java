package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A094289 Decimal expansion of Sum(1/p^p) where p is prime.
 * @author Gregory Morse
 */
public class A094289 extends RapidRationalSum {

  /** Construct the sequence. */
  public A094289() {
    super(0, 1, 1, k -> new Q(1, Functions.PRIME.z(k).pow(Functions.PRIME.z(k))));
  }
}
