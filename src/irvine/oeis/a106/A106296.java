package irvine.oeis.a106;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A106296 Period of the Lucas 4-step sequence A073817 mod prime(n).
 * @author Gregory Morse
 */
public class A106296 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A106296() {
    super(1, new A000040(), new LinearRecurrencePeriod(new int[] {1, 1, 1, 1}, new int[] {4, 1, 3, 7})::period);
  }
}
