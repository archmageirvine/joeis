package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A244541 Numbers n such that n +/- the product of digits of n are both palindromes.
 * @author Gregory Morse
 */
public class A244541 extends FilterSequence {

  /** Construct the sequence. */
  public A244541() {
    super(1, new A000027(), n -> {
      final Z p = Functions.DIGIT_PRODUCT.z(n);
      return Predicates.PALINDROME.is(n.add(p)) && Predicates.PALINDROME.is(n.subtract(p));
    });
  }
}
