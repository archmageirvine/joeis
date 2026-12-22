package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A089523 Primes p such that mu(p+1) = 1; that is, p+1 is squarefree and has an even number of distinct prime factors, where mu is the Moebius function.
 * @author Gregory Morse
 */
public class A089523 extends FilterSequence {

  /** Construct the sequence. */
  public A089523() {
    super(1, new A000040(), n -> Functions.MOBIUS.z(n.add(1)).equals(Z.valueOf(1)));
  }
}
