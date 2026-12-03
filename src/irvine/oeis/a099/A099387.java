package irvine.oeis.a099;

import irvine.oeis.DirectSequence;
import irvine.oeis.a007.A007416;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A099387 Number of partitions of the n-th minimal number into minimal numbers.
 * @author Gregory Morse
 */
public class A099387 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A099387() {
    super(1, DirectSequence.create(new A099383()), new A007416());
  }
}
