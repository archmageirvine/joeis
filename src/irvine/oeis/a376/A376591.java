package irvine.oeis.a376;

import irvine.oeis.FilterPositionSequence;

/**
 * A376591 Inflection and undulation points in the sequence of squarefree numbers (A005117).
 * @author Gregory Morse
 */
public class A376591 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376591() {
    super(1, 1, new A376590(), 0);
  }
}
