package irvine.oeis.a328;

import irvine.oeis.FilterPositionSequence;

/**
 * A328413 Numbers k such that (Z/mZ)* = C_2 X C_(2k) has solutions m, where (Z/mZ)* is the multiplicative group of integers modulo m.
 * @author Gregory Morse
 */
public class A328413 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A328413() {
    super(1, new A328412(), n -> !n.isZero());
  }
}
