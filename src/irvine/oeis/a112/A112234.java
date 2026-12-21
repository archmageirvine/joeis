package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A112234 Numbers not occurring in A112233.
 * @author Gregory Morse
 */
public class A112234 extends ComplementSequence {

  /** Construct the sequence. */
  public A112234() {
    super(1, Z.ONE, new A112233());
  }
}
