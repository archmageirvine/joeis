package irvine.oeis.a205;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.a072.A072000;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A205726 Number of semiprimes &lt;= n^2.
 * @author Gregory Morse
 */
public class A205726 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A205726() {
    super(1, DirectSequence.create(new A072000()), new A000290());
  }
}
