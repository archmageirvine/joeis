package irvine.oeis.a133;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A133247 Prime numbers p with property that no odd Fibonacci number is divisible by p.
 * @author Gregory Morse
 */
public class A133247 extends FilterSequence {

  /** Construct the sequence. */
  public A133247() {
    super(1, new A000040(), p -> QuadraticFibonacci.primeRank(1, p).mod(3) == 0);
  }
}
