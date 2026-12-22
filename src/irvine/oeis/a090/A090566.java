package irvine.oeis.a090;

import irvine.oeis.base.SquareConcatenationSequence;

/**
 * A090566 a(1) = 1; thereafter a(n) = smallest number &gt; a(n-1) such that the concatenation of a(n-1) and a(n) is a square.
 * @author Gregory Morse
 */
public class A090566 extends SquareConcatenationSequence {

  /** Construct the sequence. */
  public A090566() {
    super(1);
  }
}
