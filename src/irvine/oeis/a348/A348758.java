package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A348758 Times on a 12-hour digital clock with 6 digits at which the angle of the sector enclosing the three continuously moving hands of an analog clock has a local minimum.
 * @author Georg Fischer, Gregory Morse
 */
public class A348758 extends FiniteSequence {

  /** Construct the sequence. */
  public A348758() {
    super(1, FINITE, new Z[0]);
    for (final Z k : new A348759().getInitTerms()) {
      final int seconds = (43200 * k.intValue() + 359) / 719;
      add(Z.valueOf(10000 * (seconds / 3600) + 100 * (seconds / 60 % 60) + seconds % 60));
    }
  }
}
