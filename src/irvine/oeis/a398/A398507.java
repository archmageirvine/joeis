package irvine.oeis.a398;

import irvine.oeis.ComplementSequence;
import irvine.oeis.a380.A380699;

/**
 * A398507 Complement of A380699.
 * @author Gregory Morse
 */
public class A398507 extends ComplementSequence {

  /** Construct the sequence. */
  public A398507() {
    super(1, new A380699());
  }
}
