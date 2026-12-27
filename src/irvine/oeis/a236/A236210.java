package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A236210 Pairs of "harmonic numbers" 2^m * 3^n that differ by 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A236210 extends FiniteSequence {

  /** Construct the sequence. */
  public A236210() {
    super(1, FINITE, new Z[0]);
    // Adjacent terms are coprime. By Catalan's theorem the larger is at most 9.
    for (int n = 1; n < 9; ++n) {
      if (Functions.GPF.i(n) <= 3 && Functions.GPF.i(n + 1) <= 3) {
        add(Z.valueOf(n));
        add(Z.valueOf(n + 1));
      }
    }
  }
}
