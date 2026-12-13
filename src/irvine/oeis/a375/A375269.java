package irvine.oeis.a375;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a115.A115975;

/**
 * A375269 Partial products of A115975.
 * @author Gregory Morse
 */
public class A375269 extends PartialProductSequence {

  /** Construct the sequence. */
  public A375269() {
    super(1, new A115975());
  }
}
