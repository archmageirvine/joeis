package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A167522 Positive integers not occurring in A167500.
 * @author Gregory Morse
 */
public class A167522 extends ComplementSequence {

  /** Construct the sequence. */
  public A167522() {
    super(1, Z.ONE, new A167500());
  }
}
