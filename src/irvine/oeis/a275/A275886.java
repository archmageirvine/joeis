package irvine.oeis.a275;

import irvine.oeis.transform.RunLengthTransform;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A275886 Lengths of runs of successive terms in A275884.
 * @author Gregory Morse
 */
public class A275886 extends RunLengthTransform {

  /** Construct the sequence. */
  public A275886() {
    // Consecutive values have the same difference from their indices.
    super(1, new SingleTransformSequence(1, (v, k) -> v.subtract(k), new A275884()));
  }
}
