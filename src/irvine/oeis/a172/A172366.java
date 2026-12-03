package irvine.oeis.a172;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a072.A072931;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A172366 Number of partitions of prime(n) into the sum of two semiprimes.
 * @author Gregory Morse
 */
public class A172366 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A172366() {
    super(1, DirectSequence.create(new A072931()), new A000040());
  }
}
