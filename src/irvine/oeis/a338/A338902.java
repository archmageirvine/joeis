package irvine.oeis.a338;

import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.a101.A101048;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A338902 Number of integer partitions of the n-th semiprime into semiprimes.
 * @author Gregory Morse
 */
public class A338902 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A338902() {
    super(1, DirectSequence.create(new A101048()), new A001358());
  }
}
