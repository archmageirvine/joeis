package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A092529 Primes p such that both the digit sum of p plus p and the digit product of p plus p are also primes.
 * @author Gregory Morse
 */
public class A092529 extends FilterSequence {

  /** Construct the sequence. */
  public A092529() {
    super(1, new A000040(), p -> p.add(Functions.DIGIT_SUM.z(10, p)).isPrime() && p.add(Functions.DIGIT_PRODUCT.z(10, p)).isPrime()
        && ZUtils.digitCounts(p)[0] == 0);
  }
}
