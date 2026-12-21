package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A351222 Decimal expansion of Sum_{k&gt;=0} (-1)^k/Fibonacci(4*k+2).
 * @author Gregory Morse
 */
public class A351222 extends RapidRationalSum {

  /** Construct the sequence. */
  public A351222() {
    super(0, 0, 0, k -> new Q((k & 1) == 0 ? 1 : -1, Functions.FIBONACCI.z(4L * k + 2)));
  }
}
