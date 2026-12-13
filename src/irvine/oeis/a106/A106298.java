package irvine.oeis.a106;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A106298 Period of the Lucas 5-step sequence A074048 mod prime(n).
 * @author Gregory Morse
 */
public class A106298 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A106298() {
    super(1, new A000040(), new LinearRecurrencePeriod(new int[] {1, 1, 1, 1, 1}, new int[] {5, 1, 3, 7, 15})::period);
  }
}
