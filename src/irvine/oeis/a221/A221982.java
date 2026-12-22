package irvine.oeis.a221;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A221982 Primes p == 2 (mod 5) for which 4*p+1 is also prime.
 * @author Gregory Morse
 */
public class A221982 extends FilterSequence {

  /** Construct the sequence. */
  public A221982() {
    super(1, new A000040(), n ->
      n.mod(Z.valueOf(5)).equals(Z.valueOf(2)) && n.multiply(4).add(1).isProbablePrime());
  }
}
