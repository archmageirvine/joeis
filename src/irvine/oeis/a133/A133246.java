package irvine.oeis.a133;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A133246 Odd numbers n with property that no odd Fibonacci number is divisible by n.
 * @author Gregory Morse
 */
public class A133246 extends FilterSequence {

  /** Construct the sequence. */
  public A133246() {
    super(1, new A005408(), n -> QuadraticFibonacci.rank(1, n, 1).mod(3) == 0);
  }
}
