package irvine.oeis.a325;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A325573 Odd numbers k that have divisor d &gt; 1 such that A048720(A065621(d),k/d) = k.
 * @author Gregory Morse
 */
public class A325573 extends FilterSequence {

  /** Construct the sequence. */
  public A325573() {
    super(1, new A005408(), n -> !A325566.largest(n, false).isOne());
  }
}
