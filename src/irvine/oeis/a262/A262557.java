package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A262557 Numbers with digits in strictly decreasing order, sorted lexicographically.
 * @author Gregory Morse
 */
public class A262557 extends FiniteSequence {

  /** Construct the sequence. */
  public A262557() {
    super(1, FINITE, new Z[0]);
    for (int d = 0; d < 10; ++d) {
      generate(d, d);
    }
  }

  private void generate(final long value, final int last) {
    add(Z.valueOf(value));
    for (int d = 0; d < last; ++d) {
      generate(value * 10 + d, d);
    }
  }
}
