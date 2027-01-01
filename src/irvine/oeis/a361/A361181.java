package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A361181 Numbers such that both sum and product of the prime factors (without multiplicity) are palindromic.
 * @author Gregory Morse
 */
public class A361181 extends FilterSequence {

  /** Construct the sequence. */
  public A361181() {
    super(1, new A000027().skip(1), k -> Predicates.PALINDROME.is(Functions.SOPF.z(k)) && Predicates.PALINDROME.is(Functions.RAD.z(k)));
  }
}
