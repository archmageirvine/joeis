package irvine.oeis.a106;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A106294
 * @author Gregory Morse
 */
public class A106294 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A106294() {
    super(1, new A000040(), new LinearRecurrencePeriod(new int[] {1, 1, 1}, new int[] {3, 1, 3})::period);
  }
}
