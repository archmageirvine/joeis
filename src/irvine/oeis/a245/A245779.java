package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A245779 Numbers n such that (n/tau(n) - sigma(n)/n) &lt; 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A245779 extends FiniteSequence {

  /** Construct the sequence. */
  public A245779() {
    super(1, FINITE, new Z[0]);
    // Since tau(n) <= 2*sqrt(n) and sigma(n)/n <= 1 + log(n),
    // the difference is greater than 1 for n >= 400.
    for (long n = 1; n < 400; ++n) {
      if (n * n < Functions.SIGMA0.l(n) * (n + Functions.SIGMA1.l(n))) {
        add(Z.valueOf(n));
      }
    }
  }
}
