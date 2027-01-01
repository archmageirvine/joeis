package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A154561 Primes resulting from (sum of digits of k) + (sum of digits of prime(k)) as k runs through the positive integers.
 * @author Gregory Morse
 */
public class A154561 extends FilterSequence {

  /** Construct the sequence. */
  public A154561() {
    super(1, new SimpleTransformSequence(new A000027(), k -> Functions.DIGIT_SUM.z(k).add(Functions.DIGIT_SUM.z(Functions.PRIME.z(k)))), PRIME);
  }
}
