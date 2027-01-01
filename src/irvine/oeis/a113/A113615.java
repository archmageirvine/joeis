package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A113615 Primes in which the frequency of every digit is also prime.
 * @author Gregory Morse
 */
public class A113615 extends FilterSequence {

  /** Construct the sequence. */
  public A113615() {
    super(1, new A000040(), k -> java.util.Arrays.stream(ZUtils.digitCounts(k)).allMatch(c -> c == 0 || Z.valueOf(c).isProbablePrime()));
  }
}
