package irvine.oeis.a106;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A106293
 * @author Gregory Morse
 */
public class A106293 extends LambdaSequence {

  private static final LinearRecurrencePeriod PERIOD = new LinearRecurrencePeriod(new int[] {1, 1, 1}, new int[] {3, 1, 3});

  /** Construct the sequence. */
  public A106293() {
    super(1, n -> PERIOD.period(Z.valueOf(n)));
  }
}
