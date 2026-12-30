package irvine.oeis.a181;

import irvine.oeis.PartialProductSequence;

/**
 * A181737 Partial products of A181103.
 * @author Gregory Morse
 */
public class A181737 extends PartialProductSequence {

  /** Construct the sequence. */
  public A181737() {
    super(1, new A181103());
  }
}
