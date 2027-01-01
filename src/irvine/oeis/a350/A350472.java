package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A350472 Positive integers k such that if p is the next prime &gt; k, and q is the previous prime &lt; k, then p - k is prime and k - q is prime.
 * @author Gregory Morse
 */
public class A350472 extends FilterSequence {

  /** Construct the sequence. */
  public A350472() {
    super(1, new A000027(), k -> k.compareTo(Z.TWO) > 0 && k.subtract(Functions.PREV_PRIME.z(k)).isProbablePrime() && Functions.NEXT_PRIME.z(k).subtract(k).isProbablePrime());
  }
}
