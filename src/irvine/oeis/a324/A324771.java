package irvine.oeis.a324;

import irvine.oeis.FilterPositionSequence;

/**
 * A324771 Numbers divisible by at least one of their prime indices &gt; 1.
 * @author Gregory Morse
 */
public class A324771 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A324771() {
    super(1, 1, new A324848(true, true), k -> !k.isZero());
  }
}
