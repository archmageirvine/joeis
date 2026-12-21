package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A179918 Primes with ten embedded primes.
 * @author Gregory Morse
 */
public class A179918 extends FilterSequence {

  /** Construct the sequence. */
  public A179918() {
    super(1, new A000040(), p -> Functions.PRIME_MEMORY.l(p) == 11);
  }
}
