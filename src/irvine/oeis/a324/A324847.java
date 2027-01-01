package irvine.oeis.a324;

import irvine.oeis.FilterPositionSequence;

/**
 * A324847 Numbers divisible by at least one of their prime indices.
 * @author Gregory Morse
 */
public class A324847 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A324847() {
    super(1, 1, new A324848(), k -> !k.isZero());
  }
}
