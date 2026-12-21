package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A357969 Decimal expansion of the constant Sum_{j&gt;=0} j!/prime(j)#, where prime(j)# indicates the j-th primorial number.
 * @author Gregory Morse
 */
public class A357969 extends RapidRationalSum {

  /** Construct the sequence. */
  public A357969() {
    super(1, 0, 5, k -> new Q(Functions.FACTORIAL.z(k), Functions.PRIMORIAL_COUNT.z(k)));
  }
}
