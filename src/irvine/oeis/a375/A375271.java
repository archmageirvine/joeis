package irvine.oeis.a375;

import irvine.oeis.PartialProductSequence;

/**
 * A375271 Partial products of A375270.
 * @author Gregory Morse
 */
public class A375271 extends PartialProductSequence {

  /** Construct the sequence. */
  public A375271() {
    super(1, new A375270());
  }
}
