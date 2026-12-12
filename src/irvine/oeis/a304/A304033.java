package irvine.oeis.a304;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a303.A303981;

/**
 * A304033 Partial sums of A303981.
 * @author Gregory Morse
 */
public class A304033 extends PartialSumSequence {

  /** Construct the sequence. */
  public A304033() {
    super(0, new A303981());
  }
}
