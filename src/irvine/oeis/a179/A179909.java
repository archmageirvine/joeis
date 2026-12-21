package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A179909 Primes with only one embedded prime.
 * @author Gregory Morse
 */
public class A179909 extends FilterSequence {

  /** Construct the sequence. */
  public A179909() {
    super(1, new A000040(), p -> Functions.PRIME_MEMORY.l(p) == 2);
  }
}
