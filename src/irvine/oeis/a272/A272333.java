package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A272333 Values of Fibonacci(n+1) that divides n!.
 * @author Georg Fischer, Gregory Morse
 */
public class A272333 extends FiniteSequence {

  /** Construct the sequence. */
  public A272333() {
    super(1, FINITE, new Z[0]);
    // The admissible indices n+1 are the divisors of 24 greater than 1.
    for (int d = 2; d <= 24; ++d) {
      if (24 % d == 0) {
        add(Functions.FIBONACCI.z(d));
      }
    }
  }
}
