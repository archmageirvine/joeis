package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A348759 (43200/719)*{a(n)} are the times, measured in seconds from 00:00:00, at which the angle of the sector enclosing the three hands of an analog clock has a local minimum.
 * @author Georg Fischer, Gregory Morse
 */
public class A348759 extends FiniteSequence {

  /** Construct the sequence. */
  public A348759() {
    super(1, FINITE, new Z[0]);
    // Choose the hour-second coincidence closest to each hour-minute coincidence.
    for (int k = 0; k <= 11; ++k) {
      add(Z.valueOf((719 * k + 5) / 11));
    }
  }
}
