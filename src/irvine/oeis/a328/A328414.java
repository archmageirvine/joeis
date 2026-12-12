package irvine.oeis.a328;

import irvine.oeis.FilterPositionSequence;

/**
 * A328414 Numbers k such that (Z/mZ)* = C_2 X C_(2k) has no solutions m, where (Z/mZ)* is the multiplicative group of integers modulo m.
 * @author Gregory Morse
 */
public class A328414 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A328414() {
    super(1, new A328412(), 0);
  }
}
