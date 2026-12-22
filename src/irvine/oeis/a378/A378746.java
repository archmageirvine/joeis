package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A378746 a(n) = Product{i=n..primepi(2*prime(n))} prime(i).
 * @author Gregory Morse
 */
public class A378746 extends LambdaSequence {

  /** Construct the sequence. */
  public A378746() {
    super(1, n ->
      Integers.SINGLETON.product(n, Functions.PRIME_PI.z(Functions.PRIME.z(n)
        .multiply(2)).longValueExact(), i -> Functions.PRIME.z(i)));
  }
}
