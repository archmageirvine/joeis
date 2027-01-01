package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A293213 Primes p with phi(p-1) a primitive root modulo p, where phi(.) is Euler's totient function (A000010).
 * @author Gregory Morse
 */
public class A293213 extends FilterSequence {

  /** Construct the sequence. */
  public A293213() {
    super(1, new A000040(), p -> ZUtils.isPrimitiveRoot(Functions.PHI.z(p.subtract(1)), p));
  }
}
