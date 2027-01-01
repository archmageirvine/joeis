package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A244548 Palindromes n with nonzero digits such that n +/- the product of digits of n are both palindromes.
 * @author Gregory Morse
 */
public class A244548 extends FilterSequence {

  /** Construct the sequence. */
  public A244548() {
    super(1, new A002113(), n -> !Functions.DIGIT_PRODUCT.z(n).isZero() && Predicates.PALINDROME.is(n.subtract(Functions.DIGIT_PRODUCT.z(n))) && Predicates.PALINDROME.is(n.add(Functions.DIGIT_PRODUCT.z(n))));
  }
}
