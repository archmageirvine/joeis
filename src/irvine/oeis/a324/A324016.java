package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A324016 N-digit substring of 81654327 taken from the left.
 * @author Georg Fischer, Gregory Morse
 */
public class A324016 extends FiniteSequence {

  /** Construct the sequence. */
  public A324016() {
    super(1, FINITE, new Z[0]);
    final String s = "81654327";
    for (int n = 1; n <= s.length(); ++n) {
      add(new Z(s.substring(0, n)));
    }
  }
}
