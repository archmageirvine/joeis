package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A117477 Primes whose SOD and that of their indices are both prime and equal (indices may not be prime, but their SOD must be prime).
 * @author Gregory Morse
 */
public class A117477 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A117477() {
    super(1, (k, p) -> Functions.DIGIT_SUM.l(p) == Functions.DIGIT_SUM.l(k) && Predicates.PRIME.is(Functions.DIGIT_SUM.l(p)));
  }
}
