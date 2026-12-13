package irvine.oeis.a132;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A132632 Minimal m &gt; 0 such that Fibonacci(m) == 0 (mod n^2).
 * @author Gregory Morse
 */
public class A132632 extends LambdaSequence {

  /** Construct the sequence. */
  public A132632() {
    super(1, n -> QuadraticFibonacci.rank(1, Z.valueOf(n), 2));
  }
}
