package irvine.oeis.a309;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A309581 Primes p with 2 zeros in a fundamental period of A000129 mod p.
 * @author Gregory Morse
 */
public class A309581 extends FilterSequence {

  /** Construct the sequence. */
  public A309581() {
    super(1, new A000040(), n -> QuadraticFibonacci.zeros(2, n).equals(Z.valueOf(2)));
  }
}
