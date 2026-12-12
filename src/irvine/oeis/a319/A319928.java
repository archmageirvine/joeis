package irvine.oeis.a319;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a317.A317993;

/**
 * A319928 Numbers k such that there is no other m such that (Z/mZ)* is isomorphic to (Z/kZ)*, where (Z/kZ)* is the multiplicative group of integers modulo k.
 * @author Gregory Morse
 */
public class A319928 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A319928() {
    super(1, new A317993(), 1);
  }
}
