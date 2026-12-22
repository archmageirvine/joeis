package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A103579 Sophie Germain primes that are not Lucasian primes: primes p not 3 (mod 4) such that 2p + 1 is prime.
 * @author Gregory Morse
 */
public class A103579 extends FilterSequence {

  /** Construct the sequence. */
  public A103579() {
    super(1, new A000040(), n ->
      n.multiply(2).add(1).isProbablePrime() && !n.mod(Z.valueOf(4)).equals(Z.valueOf(3)));
  }
}
