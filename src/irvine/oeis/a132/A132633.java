package irvine.oeis.a132;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A132633 Minimal m &gt; 0 such that Fibonacci(m) == 0 (mod n^3).
 * @author Gregory Morse
 */
public class A132633 extends LambdaSequence {

  /** Construct the sequence. */
  public A132633() {
    super(1, n -> QuadraticFibonacci.rank(1, Z.valueOf(n), 3));
  }
}
