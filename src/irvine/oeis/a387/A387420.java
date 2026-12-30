package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A387420 Numbers k such that sigma(k) &lt; 2*A057521(k), where A057521(n) gives the powerful part of n, and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A387420 extends FilterSequence {

  /** Construct the sequence. */
  public A387420() {
    super(1, new A001694(), k -> Functions.SIGMA1.z(k).compareTo(k.multiply2()) < 0);
  }
}
