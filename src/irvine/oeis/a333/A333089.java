package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333089 a(n) is the denominator of Sum_{i &gt; 0} 1/(Fibonacci(i)*Fibonacci(i+2n)).
 * @author Gregory Morse
 */
public class A333089 extends LambdaSequence {

  /** Construct the sequence. */
  public A333089() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, i -> new Q(1, Functions.FIBONACCI.z(Z.TWO.multiply(i).subtract(1))
        .multiply(Functions.FIBONACCI.z(Z.TWO.multiply(i))))).divide(Functions.FIBONACCI.z(Z.TWO
        .multiply(n))).den());
  }
}
