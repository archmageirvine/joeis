package irvine.oeis.a106;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A106297 Period of the Lucas 5-step sequence A074048 mod n.
 * @author Gregory Morse
 */
public class A106297 extends LambdaSequence {

  private static final LinearRecurrencePeriod PERIOD = new LinearRecurrencePeriod(new int[] {1, 1, 1, 1, 1}, new int[] {5, 1, 3, 7, 15});

  /** Construct the sequence. */
  public A106297() {
    super(1, n -> PERIOD.period(Z.valueOf(n)));
  }
}
