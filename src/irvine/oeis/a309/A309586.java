package irvine.oeis.a309;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A309586 Primes p with 1 zero in a fundamental period of A006190 mod p.
 * @author Gregory Morse
 */
public class A309586 extends FilterSequence {

  /** Construct the sequence. */
  public A309586() {
    super(1, new A000040(), n -> QuadraticFibonacci.zeros(3, n).equals(Z.valueOf(1)));
  }
}
