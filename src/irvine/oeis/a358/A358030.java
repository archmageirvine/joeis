package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A358030 Decimal expansion of the constant Sum_{j&gt;=0} j!!/prime(j)#, where prime(j)# indicates the j-th primorial number and j!! is the double factorial of j.
 * @author Gregory Morse
 */
public class A358030 extends RapidRationalSum {

  /** Construct the sequence. */
  public A358030() {
    super(1, 0, 5, k -> new Q(Functions.MULTIFACTORIAL.z(2, k), Functions.PRIMORIAL_COUNT.z(k)));
  }
}
