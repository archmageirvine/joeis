package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A107950 Boling's constant, the decimal expansion of Sum_{i&gt;=1} i(i+1) / (2*Product_{j=0..i-1} i!/j!).
 * @author Gregory Morse
 */
public class A107950 extends RapidRationalSum {

  /** Construct the sequence. */
  public A107950() {
    super(1, 1, 1, k -> new Q(Binomial.binomial(k + 1L, 2).multiply(Functions.SUPERFACTORIAL.z(k - 1)), Functions.FACTORIAL.z(k).pow(k)));
  }
}
