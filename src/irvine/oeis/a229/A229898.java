package irvine.oeis.a229;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a032.A032020;

/**
 * A229898 Number of positive c-squarefree numbers (A233564) less than 2^n.
 * @author Gregory Morse
 */
public class A229898 extends PartialSumSequence {

  /** Construct the sequence. */
  public A229898() {
    super(0, new A032020().skip().prepend(0));
  }
}
