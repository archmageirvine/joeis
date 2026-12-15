package irvine.oeis.a268;

import irvine.oeis.FilterSequence;

/**
 * A268679
 * @author Gregory Morse
 */
public class A268679 extends FilterSequence {

  /** Construct the sequence. */
  public A268679() {
    super(1, new A268389(), k -> !k.isZero());
  }
}
