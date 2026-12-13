package irvine.oeis.a255;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A255569 Primes whose binary representation encodes an irreducible polynomial over GF(2) and has a nonprime number of 1's.
 * @author Gregory Morse
 */
public class A255569 extends FilterSequence {

  /** Construct the sequence. */
  public A255569() {
    super(new A000040(), p -> !Z.valueOf(p.bitCount()).isProbablePrime() && BinaryPolynomial.isIrreducible(p));
  }
}
