package irvine.oeis.a265;

import irvine.oeis.base.SquareConcatenationSequence;

/**
 * A265152 a(1) = 14, a(n) = smallest number &gt; a(n-1) such that the concatenation of a(n-1) and a(n) is a square.
 * @author Gregory Morse
 */
public class A265152 extends SquareConcatenationSequence {

  /** Construct the sequence. */
  public A265152() {
    super(14);
  }
}
