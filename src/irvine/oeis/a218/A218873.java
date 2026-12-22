package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218873 Denominator of Sum_{i = Fibonacci(n-1)+1..Fibonacci(n)} 1/i.
 * @author Gregory Morse
 */
public class A218873 extends LambdaSequence {

  /** Construct the sequence. */
  public A218873() {
    super(1, n ->
      Rationals.SINGLETON.sum(Functions.FIBONACCI.z(Z.valueOf(n).subtract(1)).add(1).longValueExact(),
        Functions.FIBONACCI.z(n).longValueExact(), i -> new Q(1, i)).den());
  }
}
