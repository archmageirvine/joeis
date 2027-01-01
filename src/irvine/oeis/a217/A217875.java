package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A217875 Primes which have the same (base 10) digital sum A007953 as the next smaller and next larger prime.
 * @author Gregory Morse
 */
public class A217875 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A217875() {
    super(1, p -> {
      final long sum = Functions.DIGIT_SUM.l(p);
      return p.isOdd() && sum == Functions.DIGIT_SUM.l(Functions.NEXT_PRIME.z(p))
        && sum == Functions.DIGIT_SUM.l(Functions.PREV_PRIME.z(p));
    });
  }
}
