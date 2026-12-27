package irvine.oeis.a376;

import irvine.oeis.DirectSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000244;

/**
 * A376454 n in base whose place values are a modified ternary sequence; see Comments.
 * @author Gregory Morse
 */
public class A376454 extends A376450 {

  /** Construct the sequence. */
  public A376454() {
    super(DirectSequence.create(new PrependSequence(0, new A000244().skip(1), 1, 2)), 0);
  }
}
