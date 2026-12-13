package irvine.oeis.a325;

import irvine.oeis.FilterSequence;

/**
 * A325571 Composite numbers n that have no divisor d &gt; 1 such that A048720(A065621(d),n/d) = n.
 * @author Gregory Morse
 */
public class A325571 extends FilterSequence {

  /** Construct the sequence. */
  public A325571() {
    super(1, new A325570(), COMPOSITE);
  }
}
