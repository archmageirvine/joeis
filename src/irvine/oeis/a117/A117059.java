package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A117059 Palindromes for which the multiplicative digital root is a prime.
 * @author Gregory Morse
 */
public class A117059 extends FilterSequence {

  /** Construct the sequence. */
  public A117059() {
    super(1, new A002113(), n -> n.signum() > 0 && Functions.DIGIT_PRODUCT_ROOT.z(n).isProbablePrime());
  }
}
