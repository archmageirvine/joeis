package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A393537 a(0) = 1, a(n) = prime(n)^n * Product_{i=n+1..2*n-1} prime(i).
 * @author Gregory Morse
 */
public class A393537 extends LambdaSequence {

  /** Construct the sequence. */
  public A393537() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Functions.PRIME.z(n).pow(n)
        .multiply(Integers.SINGLETON.product(Z.valueOf(n).add(1).longValueExact(), Z.TWO.multiply(n)
        .subtract(1).longValueExact(), i -> Functions.PRIME.z(i))));
  }
}
