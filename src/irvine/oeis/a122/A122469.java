package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.Roman;

/**
 * A122469 Write Roman numerals I, V, X, L, C, D, M in increasing order: [I], [I][V], [I][V][X], ..., etc.
 * @author Georg Fischer, Gregory Morse
 */
public class A122469 extends FiniteSequence {

  /** Construct the sequence. */
  public A122469() {
    super(1, FINITE, new Z[0]);
    final StringBuilder sb = new StringBuilder();
    for (final char c : "IVXLCDM".toCharArray()) {
      sb.append(Roman.parse(String.valueOf(c)));
      add(new Z(sb.toString()));
    }
  }
}
