package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A255219 Squarefree numbers k such that mu(k) = mu(phi(k)) where mu(k) is the M\u00f6bius function and phi(k) is Euler's totient function.
 * @author Gregory Morse
 */
public class A255219 extends FilterSequence {

  /** Construct the sequence. */
  public A255219() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.MOBIUS.z(n).add(Functions.MOBIUS.z(Functions.PHI.z(n))).abs().equals(Z.valueOf(2)));
  }
}
