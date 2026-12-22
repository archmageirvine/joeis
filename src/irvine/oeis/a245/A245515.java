package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A245515 a(n) = n*floor(mod((gcd(n, Fibonacci((-1)^n + n))), 1 + n)/n) for n&gt;=2.
 * @author Gregory Morse
 */
public class A245515 extends LambdaSequence {

  /** Construct the sequence. */
  public A245515() {
    super(1, n ->
      new Q(Functions.GCD.z(Z.valueOf(n), Functions.FIBONACCI.z(Z.valueOf(-1).pow(n).add(n))).mod(Z.ONE
        .add(n)), n).floor().multiply(n));
  }
}
