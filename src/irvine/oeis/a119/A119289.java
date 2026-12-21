package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A119289 Prime numbers p such that there is no prime between 10*p and 10*p+9 inclusive.
 * @author Gregory Morse
 */
public class A119289 extends FilterSequence {

  /** Construct the sequence. */
  public A119289() {
    super(1, new A000040(), n ->
      Functions.PRIME_PI.z(n.multiply(10).add(9)).subtract(Functions.PRIME_PI.z(n
        .multiply(10))).equals(Z.valueOf(0)));
  }
}
