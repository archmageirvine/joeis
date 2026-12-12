package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.a006.A006881;
import irvine.oeis.closure.PrimeMultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A339113 Products of primes of squarefree semiprime index (A322551).
 * @author Gregory Morse
 */
public class A339113 extends PrimeMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A339113() {
    super(1, new SimpleTransformSequence(new A006881(), Functions.PRIME::z));
  }
}
