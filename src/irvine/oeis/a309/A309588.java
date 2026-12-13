package irvine.oeis.a309;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A309588 Primes p with 4 zeros in a fundamental period of A006190 mod p.
 * @author Gregory Morse
 */
public class A309588 extends FilterSequence {

  /** Construct the sequence. */
  public A309588() {
    super(1, new A000040(), n -> QuadraticFibonacci.zeros(3, n).equals(Z.valueOf(4)));
  }
}
