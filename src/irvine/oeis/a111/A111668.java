package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A111668 Primes p such that p-1 has a prime factor &gt; sqrt(p-1).
 * @author Gregory Morse
 */
public class A111668 extends FilterSequence {

  /** Construct the sequence. */
  public A111668() {
    super(1, new A000040(), p -> !p.equals(Z.TWO) && Functions.GPF.z(p.subtract(1)).square().compareTo(p.subtract(1)) > 0);
  }
}
