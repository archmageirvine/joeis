package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A219251 Numbers such that the absolute difference of a pair of adjacent decimal digits is not prime.
 * @author Gregory Morse
 */
public class A219251 extends ComplementSequence {

  /** Construct the sequence. */
  public A219251() {
    super(1, Z.ONE, new A219248());
  }
}
