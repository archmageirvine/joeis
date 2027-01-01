package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A387192 Primes prime(k) whose sum of digits and sum of digits of k are prime.
 * @author Gregory Morse
 */
public class A387192 extends FilterSequence {

  /** Construct the sequence. */
  public A387192() {
    super(1, new A000040(), (k, n) -> Functions.DIGIT_SUM.z(k).isProbablePrime() && Functions.DIGIT_SUM.z(n).isProbablePrime());
  }
}
