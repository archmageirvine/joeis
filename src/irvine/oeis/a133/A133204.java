package irvine.oeis.a133;

import irvine.math.z.PellConvergents;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A133204 Primes p such that the non-Pellian equation x^2-2py^2=-1 is solvable.
 * @author Gregory Morse
 */
public class A133204 extends FilterSequence {

  /** Construct the sequence. */
  public A133204() {
    super(1, new A000040(), p -> !Z.TWO.equals(p) && PellConvergents.hasNorm(p.multiply2().longValueExact(), -1));
  }
}
