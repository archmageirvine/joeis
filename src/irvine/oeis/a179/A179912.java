package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A179912 Primes with four embedded primes.
 * @author Gregory Morse
 */
public class A179912 extends FilterSequence {

  /** Construct the sequence. */
  public A179912() {
    super(1, new A000040(), p -> Functions.PRIME_MEMORY.l(p) == 5);
  }
}
