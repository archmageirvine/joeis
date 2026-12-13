package irvine.oeis.a106;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A106303 Period of the Fibonacci 5-step sequence A001591 mod n.
 * @author Gregory Morse
 */
public class A106303 extends LambdaSequence {

  private static final LinearRecurrencePeriod PERIOD = new LinearRecurrencePeriod(new int[] {1, 1, 1, 1, 1}, new int[] {0, 0, 0, 0, 1});

  /** Construct the sequence. */
  public A106303() {
    super(1, n -> PERIOD.period(Z.valueOf(n)));
  }
}
