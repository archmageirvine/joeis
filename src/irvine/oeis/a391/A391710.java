package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A391710 Decimal expansion of Sum_{k&gt;=1} lambda(k)/Fibonacci(2*k), where lambda is the Liouville lambda function (A008836).
 * @author Gregory Morse
 */
public class A391710 extends RapidRationalSum {

  /** Construct the sequence. */
  public A391710() {
    super(0, 1, 3, k -> new Q(Functions.LIOUVILLE_LAMBDA.z(k), Functions.FIBONACCI.z(2L * k)));
  }
}
