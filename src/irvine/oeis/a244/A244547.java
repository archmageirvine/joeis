package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a052.A052382;

/**
 * A244547 Numbers k with nonzero digits such that k +/- the product of digits of k are both palindromes.
 * @author Gregory Morse
 */
public class A244547 extends FilterSequence {

  /** Construct the sequence. */
  public A244547() {
    super(1, new A052382(), n -> Predicates.PALINDROME.is(n.subtract(Functions.DIGIT_PRODUCT.z(n))) && Predicates.PALINDROME.is(n.add(Functions.DIGIT_PRODUCT.z(n))));
  }
}
