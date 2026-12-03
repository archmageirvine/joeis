package irvine.oeis.a338;

import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002100;
import irvine.oeis.a006.A006881;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A338903 Number of integer partitions of the n-th squarefree semiprime into squarefree semiprimes.
 * @author Gregory Morse
 */
public class A338903 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A338903() {
    super(1, DirectSequence.create(new A002100()), new A006881());
  }
}
