package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A114341 Palindromes n such that n+(product of digits of n) gives a larger palindrome.
 * @author Gregory Morse
 */
public class A114341 extends FilterSequence {

  /** Construct the sequence. */
  public A114341() {
    super(1, new A002113(), n -> {
      final Z p = Functions.DIGIT_PRODUCT.z(n);
      return !p.isZero() && Predicates.PALINDROME.is(n.add(p));
    });
  }
}
