package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A229761 Zeroless numbers n such that n and n - (product of digits of n) are both palindromes.
 * @author Gregory Morse
 */
public class A229761 extends FilterSequence {

  /** Construct the sequence. */
  public A229761() {
    super(1, new A002113(), n -> !Functions.DIGIT_PRODUCT.z(n).isZero() && Predicates.PALINDROME.is(n.subtract(Functions.DIGIT_PRODUCT.z(n))));
  }
}
