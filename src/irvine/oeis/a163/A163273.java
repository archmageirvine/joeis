package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a036.A036742;

/**
 * A163273 Fixed points of A036742.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A163273 extends FiniteSequence {

  /** Construct the sequence. */
  public A163273() {
    super(1, FINITE, new Z[0]);
    final A036742 seq = new A036742();
    for (int n = 1; n <= seq.size(); ++n) {
      if (seq.a(n).equals(Z.valueOf(n))) {
        add(Z.valueOf(n));
      }
    }
  }
}
