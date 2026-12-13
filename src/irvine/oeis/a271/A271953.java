package irvine.oeis.a271;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A271953 a(n) is the period of A000930 modulo n.
 * @author Gregory Morse
 */
public class A271953 extends LambdaSequence {

  private static final LinearRecurrencePeriod PERIOD = new LinearRecurrencePeriod(new int[] {1, 0, 1}, new int[] {1, 1, 1});

  /** Construct the sequence. */
  public A271953() {
    super(1, n -> PERIOD.period(Z.valueOf(n)));
  }
}
