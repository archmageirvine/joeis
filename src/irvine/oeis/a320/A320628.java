package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.closure.PrimeMultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A320628 Products of primes of nonprime index.
 * @author Gregory Morse
 */
public class A320628 extends PrimeMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A320628() {
    super(1, new SimpleTransformSequence(new FilterSequence(1, new A000027(), FilterSequence.NONPRIME), Functions.PRIME::z));
  }
}
