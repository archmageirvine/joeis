package irvine.oeis.a213;

import irvine.oeis.ComplementSequence;
import irvine.oeis.a179.A179016;

/**
 * A213713 Complement of A179016.
 * @author Gregory Morse
 */
public class A213713 extends ComplementSequence {

  /** Construct the sequence. */
  public A213713() {
    super(new A179016());
  }
}
