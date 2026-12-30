package irvine.oeis.a122;

import irvine.oeis.FilterPositionSequence;

/**
 * A122137 Indices n such that A122136[n] = 1, or A024450[n] divides A002110[n].
 * @author Gregory Morse
 */
public class A122137 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A122137() {
    super(1, 1, new A122136(), 1);
  }
}
