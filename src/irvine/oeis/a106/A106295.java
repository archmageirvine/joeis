package irvine.oeis.a106;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A106295 Period of the Lucas 4-step sequence A073817 mod n.
 * @author Gregory Morse
 */
public class A106295 extends LambdaSequence {

  private static final LinearRecurrencePeriod PERIOD = new LinearRecurrencePeriod(new int[] {1, 1, 1, 1}, new int[] {4, 1, 3, 7});

  /** Construct the sequence. */
  public A106295() {
    super(1, n -> PERIOD.period(Z.valueOf(n)));
  }
}
