package irvine.oeis.a402;

import irvine.oeis.a122.A122245;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402823 Midpoint height of the Dyck path constructed in A122245.
 * @author Gregory Morse
 */
public class A402823 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402823() {
    super(1, new A122245(), A402820::excess);
  }
}
