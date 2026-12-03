package irvine.oeis.a399;

import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.a061.A061358;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A399276 Number of ways writing the n-th semiprime as a sum of two primes.
 * @author Gregory Morse
 */
public class A399276 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A399276() {
    super(1, DirectSequence.create(new A061358()), new A001358());
  }
}
