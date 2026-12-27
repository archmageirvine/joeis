package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.base.CompositionResistanceCounts;

/**
 * A329743 Number of compositions of n with runs-resistance n - 3.
 * @author Georg Fischer, Gregory Morse
 */
public class A329743 extends FiniteSequence {

  /** Construct the sequence. */
  public A329743() {
    super(0, FINITE, new Z[0]);
    // Resistance is at most the length: a step shortens a word or produces all ones.
    // Thus at most three parts exceed 1, so at most seven runs remain after one step.
    final CompositionResistanceCounts counts = new CompositionResistanceCounts(false);
    final Z[] values = new Z[12];
    int last = 0;
    for (int n = 3; n < values.length; ++n) {
      values[n] = counts.runs(n, n - 3);
      if (!values[n].isZero()) {
        last = n;
      }
    }
    for (int n = 0; n <= last; ++n) {
      add(n < 3 ? Z.ZERO : values[n]);
    }
  }
}
