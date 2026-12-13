package irvine.oeis.a104;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A104217 Period of Perrin (0,2,3,2,5,5,..., A001608) sequence mod n.
 * @author Gregory Morse
 */
public class A104217 extends LambdaSequence {

  private static final LinearRecurrencePeriod PERIOD = new LinearRecurrencePeriod(new int[] {1, 1, 0}, new int[] {0, 2, 3});

  /** Construct the sequence. */
  public A104217() {
    super(1, n -> PERIOD.period(Z.valueOf(n)));
  }
}
