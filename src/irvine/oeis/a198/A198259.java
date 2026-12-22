package irvine.oeis.a198;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A198259 a(n) = Sum_{k=1..n} F(n mod k) where F = A000045, the Fibonacci numbers.
 * @author Gregory Morse
 */
public class A198259 extends LambdaSequence {

  /** Construct the sequence. */
  public A198259() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Functions.FIBONACCI.z(Z.valueOf(n).mod(Z.valueOf(k)))));
  }
}
