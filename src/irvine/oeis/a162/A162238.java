package irvine.oeis.a162;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a116.A116369;

/**
 * A162238 Years in which January first falls on a Monday (since 2001).
 * @author Gregory Morse
 */
public class A162238 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A162238() {
    super(1, 2001, new A116369().skip(1), 2);
  }
}
