package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A179922 Primes with twelve embedded primes.
 * @author Gregory Morse
 */
public class A179922 extends FilterSequence {

  /** Construct the sequence. */
  public A179922() {
    super(1, new A000040(), p -> Functions.PRIME_MEMORY.l(p) == 13);
  }
}
