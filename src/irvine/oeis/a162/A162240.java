package irvine.oeis.a162;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a116.A116369;

/**
 * A162240 Years in which January first falls on a Wednesday (since 2001).
 * @author Gregory Morse
 */
public class A162240 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A162240() {
    super(1, 2001, new A116369().skip(1), 4);
  }
}
