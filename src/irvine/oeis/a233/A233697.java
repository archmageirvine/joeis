package irvine.oeis.a233;

import java.time.Month;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A233697 Duration in months between successive instances of a given Julian calendar day of the month falling on a specified day of the week.
 * @author Georg Fischer, Gregory Morse
 */
public class A233697 extends FiniteSequence {

  /** Construct the sequence. */
  public A233697() {
    super(1, FINITE, new Z[0]);
    int days = 0;
    int last = 0;
    for (int k = 1; k <= 28 * 12; ++k) {
      days += Month.of((k - 1) % 12 + 1).length((k - 1) / 12 % 4 == 0);
      if (days % 7 == 0) {
        add(Z.valueOf(k - last));
        last = k;
      }
    }
  }
}
