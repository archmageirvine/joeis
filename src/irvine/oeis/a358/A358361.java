package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A358361 Decimal expansion of the constant Sum_{j&gt;=0} j!!/(2*j)!, where j!! indicates the double factorial of j.
 * @author Gregory Morse
 */
public class A358361 extends RapidRationalSum {

  /** Construct the sequence. */
  public A358361() {
    super(1, 0, 2, k -> new Q(Functions.MULTIFACTORIAL.z(2, k), Functions.FACTORIAL.z(2L * k)));
  }
}
