package irvine.oeis.a381;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381508 Pisano period of Hexanacci numbers (A001592) mod n.
 * @author Gregory Morse
 */
public class A381508 extends LambdaSequence {

  private static final LinearRecurrencePeriod PERIOD = new LinearRecurrencePeriod(new int[] {1, 1, 1, 1, 1, 1}, new int[] {0, 0, 0, 0, 0, 1});

  /** Construct the sequence. */
  public A381508() {
    super(1, n -> PERIOD.period(Z.valueOf(n)));
  }
}
