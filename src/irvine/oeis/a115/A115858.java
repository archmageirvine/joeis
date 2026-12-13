package irvine.oeis.a115;

import irvine.oeis.FilterSequence;

/**
 * A115858 Odd terms in A115857.
 * @author Gregory Morse
 */
public class A115858 extends FilterSequence {

  /** Construct the sequence. */
  public A115858() {
    super(1, new A115857(), ODD);
  }
}
