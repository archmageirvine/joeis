package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A167521 Positive integers not occurring in A167520.
 * @author Gregory Morse
 */
public class A167521 extends ComplementSequence {

  /** Construct the sequence. */
  public A167521() {
    super(1, Z.ONE, new A167520());
  }
}
