package irvine.oeis.a219;

import irvine.oeis.DirectSequence;
import irvine.oeis.a220.A220655;
import irvine.oeis.a220.A220664;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A219664 Repeating part of A220664: First differences of the numbers given as concatenation of permutations of (1,...,m) for sufficiently large m.
 * @author Gregory Morse
 */
public class A219664 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A219664() {
    super(1, DirectSequence.create(new A220664()), new A220655());
  }
}
