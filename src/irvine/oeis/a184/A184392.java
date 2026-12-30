package irvine.oeis.a184;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A184392 a(n) is the product of palindromic divisors of n.
 * @author Gregory Morse
 */
public class A184392 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A184392() {
    super(1, Z.ONE, Z::multiply, (n, d) -> Predicates.PALINDROME.is(d) ? d : Z.ONE);
  }
}
