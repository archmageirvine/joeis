package irvine.oeis.a217;

import irvine.oeis.FilterPositionSequence;

/**
 * A217744 Numbers whose Collatz trajectory contains equal number of terms of the form 4k+1 and 4k+3.
 * @author Gregory Morse
 */
public class A217744 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A217744() {
    super(1, 1, new A217743(), 0);
  }
}
