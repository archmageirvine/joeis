package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A291205 Numbers n such that psi(n) = phi(m) has no solution for any m (psi(n) = A001615(n) and phi(m) = A000010(m)).
 * @author Gregory Morse
 */
public class A291205 extends FilterSequence {

  /** Construct the sequence. */
  public A291205() {
    super(1, new A000027(), n -> InverseEuler.inversePhi(Functions.DEDEKIND_PSI.z(n)).isEmpty());
  }
}
