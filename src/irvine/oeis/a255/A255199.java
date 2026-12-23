package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A255199 Numbers k such that mu(k) = mu(phi(k)) where mu(k) is the M\u00f6bius function and phi(k) is Euler's totient function.
 * @author Gregory Morse
 */
public class A255199 extends FilterSequence {

  /** Construct the sequence. */
  public A255199() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.MOBIUS.z(n).equals(Functions.MOBIUS.z(Functions.PHI.z(n))));
  }
}
