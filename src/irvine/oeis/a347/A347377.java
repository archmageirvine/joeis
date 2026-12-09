package irvine.oeis.a347;

import irvine.oeis.a280.A280692;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A347377 M\u00f6bius transform of A280692, A003961(n) - A250469(n).
 * @author Gregory Morse
 */
public class A347377 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A347377() {
    super(new A280692(), 0);
    next();
  }
}
