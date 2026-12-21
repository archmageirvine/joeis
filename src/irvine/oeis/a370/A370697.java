package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A370697 Decimal expansion of Sum_{p prime} 1/p!^p.
 * @author Gregory Morse
 */
public class A370697 extends RapidRationalSum {

  /** Construct the sequence. */
  public A370697() {
    super(0, 1, 1, k -> new Q(1, Functions.FACTORIAL.z(Functions.PRIME.l(k)).pow(Functions.PRIME.z(k))));
  }
}
