package irvine.oeis.a113;

import irvine.oeis.FilterPositionSequence;

/**
 * A113586 Indices of terms of A113585 such that n divides A113585(n).
 * @author Gregory Morse
 */
public class A113586 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A113586() {
    super(1, 1, new A113585(), (n, v) -> v.mod(n) == 0);
  }
}
