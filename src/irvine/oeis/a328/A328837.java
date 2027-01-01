package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A328837 Numbers k for which A328403(k) = A276086(A276086(A276086(k))) is squarefree.
 * @author Gregory Morse
 */
public class A328837 extends FilterSequence {

  /** Construct the sequence. */
  public A328837() {
    super(1, new A001477(), n -> {
      Z k = Functions.PRIMORIAL_BASE_EXP.z(Functions.PRIMORIAL_BASE_EXP.z(n));
      for (int i = 1; !k.isZero(); ++i) {
        final long p = Functions.PRIME.l(i);
        if (k.mod(p) > 1) {
          return false;
        }
        k = k.divide(p);
      }
      return true;
    });
  }
}
