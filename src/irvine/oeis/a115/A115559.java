package irvine.oeis.a115;

import irvine.oeis.FilterSequence;

/**
 * A115559 Nonprime terms of A115558.
 * @author Gregory Morse
 */
public class A115559 extends FilterSequence {

  /** Construct the sequence. */
  public A115559() {
    super(1, new A115558(), NONPRIME);
  }
}
