package irvine.oeis.a271;

import irvine.math.z.LinearRecurrencePeriod;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A271901 Length of period of Narayana sequence A000930 modulo n-th prime.
 * @author Gregory Morse
 */
public class A271901 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A271901() {
    super(1, new A000040(), new LinearRecurrencePeriod(new int[] {1, 0, 1}, new int[] {1, 1, 1})::period);
  }
}
