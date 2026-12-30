package irvine.oeis.a268;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a047.A047999;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A268233 Excess of number of 1's over number of 0's in terms 0 through n of A047999.
 * @author Gregory Morse
 */
public class A268233 extends PartialSumSequence {

  /** Construct the sequence. */
  public A268233() {
    super(0, new SimpleTransformSequence(0, new A047999(), t -> t.multiply2().subtract(1)));
  }
}
