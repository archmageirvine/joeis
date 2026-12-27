package irvine.oeis.a328;

import irvine.oeis.ComplementSequence;

/**
 * A328241 Numbers n for which A327860(n) = A003415(A276086(n)) is not a squarefree number.
 * @author Gregory Morse
 */
public class A328241 extends ComplementSequence {

  /** Construct the sequence. */
  public A328241() {
    super(new A328242());
  }
}
