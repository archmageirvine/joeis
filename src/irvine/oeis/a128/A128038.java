package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A128038 Primes p such that p1=2p-33 and p2=2p+33 are consecutive primes.
 * @author Gregory Morse
 */
public class A128038 extends FilterSequence {

  /** Construct the sequence. */
  public A128038() {
    super(1, new A000040(), n ->
      n.multiply(2).subtract(33).abs().isProbablePrime() && Functions.NEXT_PRIME.z(n.multiply(2)
        .subtract(33)).subtract(n.multiply(2).subtract(33)).equals(Z.valueOf(66)));
  }
}
