package irvine.oeis.a275;

import irvine.oeis.a199.A199134;
import irvine.oeis.transform.RunLengthTransform;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A275885 Lengths of runs of successive terms in A199134.
 * @author Gregory Morse
 */
public class A275885 extends RunLengthTransform {

  /** Construct the sequence. */
  public A275885() {
    // Consecutive values have the same difference from their indices.
    super(1, new SingleTransformSequence(1, (v, k) -> v.subtract(k), new A199134()));
  }
}
