package irvine.oeis.a325;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A325572 Numbers n that have divisor d &gt; 1 such that A048720(A065621(d),n/d) = n.
 * @author Gregory Morse
 */
public class A325572 extends FilterSequence {

  /** Construct the sequence. */
  public A325572() {
    super(1, new A000027(), n -> !A325566.largest(n, false).isOne());
  }
}
