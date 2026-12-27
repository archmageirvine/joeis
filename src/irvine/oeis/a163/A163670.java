package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A163670 Numbers whose English name (excluding spaces and hyphens) is written with only straight line segments (chisel strokes).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A163670 extends FiniteSequence {

  /** Construct the sequence. */
  public A163670() {
    super(1, FINITE, new Z[0]);
    // The names of all higher scales contain curved letters.
    for (int n = 0; n < 100; ++n) {
      if (English.SINGLETON.toRawText(n).chars().allMatch(c -> "aefhiklmntvwxyz".indexOf(c) >= 0)) {
        add(Z.valueOf(n));
      }
    }
  }
}
