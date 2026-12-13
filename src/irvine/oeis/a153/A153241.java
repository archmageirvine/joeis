package irvine.oeis.a153;

import irvine.oeis.a014.A014486;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A153241 Balance of general trees as ordered by A014486, variant B.
 * @author Gregory Morse
 */
public class A153241 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A153241() {
    super(new A014486(), k -> A153240.balance(k, false));
  }
}
