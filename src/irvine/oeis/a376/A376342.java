package irvine.oeis.a376;

import irvine.oeis.FilterPositionSequence;

/**
 * A376342 Positions of 1's in the run-compression (A376305) of the first differences (A076259) of the squarefree numbers (A005117).
 * @author Gregory Morse
 */
public class A376342 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376342() {
    super(1, 1, new A376305(), 1);
  }
}
