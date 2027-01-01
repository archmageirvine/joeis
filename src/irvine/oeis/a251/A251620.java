package irvine.oeis.a251;

import irvine.oeis.DistinctSequence;
import irvine.oeis.a249.A249943;

/**
 * A251620 Distinct terms in A249943.
 * @author Gregory Morse
 */
public class A251620 extends DistinctSequence {

  /** Construct the sequence. */
  public A251620() {
    super(1, new A249943());
  }
}
