package irvine.oeis.a083;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A083513 Palindromes in A083512.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A083513 extends FiniteSequence {

  /** Construct the sequence. */
  public A083513() {
    super(1, FINITE, new Z[0]);
    for (final Z n : new A083512().getInitTerms()) {
      if (Predicates.PALINDROME.is(10, n)) {
        add(n);
      }
    }
  }
}
