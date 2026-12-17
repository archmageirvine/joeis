package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A038378 Integers which have more distinct digits than any smaller number.
 * @author Georg Fischer, Gregory Morse
 */
public class A038378 extends FiniteSequence {

  /** Construct the sequence. */
  public A038378() {
    super(1, FINITE, new Z[0]);
    add(Z.ZERO);
    long k = 10;
    add(Z.TEN);
    for (int d = 2; d < 10; ++d) {
      k = 10 * k + d;
      add(Z.valueOf(k));
    }
  }
}
