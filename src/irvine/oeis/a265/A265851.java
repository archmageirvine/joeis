package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A265851 Primes p such that phi(p-2) = phi(p+5) - 2.
 * @author Gregory Morse
 */
public class A265851 extends FilterSequence {

  /** Construct the sequence. */
  public A265851() {
    super(1, new A000040(), p -> !p.equals(Z.TWO) && Functions.PHI.z(p.subtract(2)).equals(Functions.PHI.z(p.add(5)).subtract(2)));
  }
}
