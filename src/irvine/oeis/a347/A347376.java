package irvine.oeis.a347;

import irvine.oeis.a250.A250469;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A347376 M\u00f6bius transform of A250469.
 * @author Gregory Morse
 */
public class A347376 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A347376() {
    super(new A250469(), 0);
    next();
  }
}
