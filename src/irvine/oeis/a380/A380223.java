package irvine.oeis.a380;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a379.A379880;

/**
 * A380223 Positions of ones in A379880.
 * @author Gregory Morse
 */
public class A380223 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A380223() {
    super(1, 1, new A379880(), 1);
  }
}
