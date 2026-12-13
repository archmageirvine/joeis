package irvine.oeis.a092;

import irvine.oeis.FilterPositionSequence;

/**
 * A092428 Numbers n such that A092255(n) == 2 (mod 3).
 * @author Gregory Morse
 */
public class A092428 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A092428() {
    super(1, 0, new A092255(), k -> k.mod(3) == 2);
  }
}
