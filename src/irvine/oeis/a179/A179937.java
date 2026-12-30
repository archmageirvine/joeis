package irvine.oeis.a179;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A179937 a(n) is the product of the non-palindromic divisors of n.
 * @author Gregory Morse
 */
public class A179937 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A179937() {
    super(1, Z.ONE, Z::multiply, (n, d) -> !Predicates.PALINDROME.is(d) ? d : Z.ONE);
  }
}
