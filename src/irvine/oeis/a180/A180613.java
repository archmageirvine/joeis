package irvine.oeis.a180;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a006.A006530;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A180613 The number of palindromic primes in the first n terms of A006530.
 * @author Gregory Morse
 */
public class A180613 extends PartialSumSequence {

  /** Construct the sequence. */
  public A180613() {
    super(1, new SimpleTransformSequence(new A006530(), v -> Predicates.PALINDROME.is(v) && v.isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
