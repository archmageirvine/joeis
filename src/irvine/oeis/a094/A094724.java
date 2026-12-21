package irvine.oeis.a094;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A094724 Decimal expansion of Sum(1/c^c) where c is nonprime.
 * @author Gregory Morse
 */
public class A094724 extends RapidRationalSum {

  /** Construct the sequence. */
  public A094724() {
    super(1, 1, -1, k -> new Q(Z.valueOf(k).isPrime() ? 0 : 1, Z.valueOf(k).pow(k)));
  }
}
