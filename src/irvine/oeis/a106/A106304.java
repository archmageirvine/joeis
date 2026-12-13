package irvine.oeis.a106;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A106304 Period of the Fibonacci 5-step sequence A001591 mod prime(n).
 * @author Gregory Morse
 */
public class A106304 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A106304() {
    super(1, new A000040(), new LinearRecurrencePeriod(new int[] {1, 1, 1, 1, 1}, new int[] {0, 0, 0, 0, 1})::period);
  }
}
