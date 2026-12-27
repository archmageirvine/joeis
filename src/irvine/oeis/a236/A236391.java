package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A236391 Positive numbers n such that 100*n^2/(100+n^2) are integers.
 * @author Georg Fischer, Gregory Morse
 */
public class A236391 extends FiniteSequence {

  /** Construct the sequence. */
  public A236391() {
    super(1, FINITE, new Z[0]);
    // 100*n^2/(100+n^2) = 100 - 10000/(100+n^2).
    for (int n = 1; 100 + n * n <= 10000; ++n) {
      if (10000 % (100 + n * n) == 0) {
        add(Z.valueOf(n));
      }
    }
  }
}
