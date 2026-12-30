package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A206929 Position of n+sin(n) when {k+cos(k)} and {k+sin(k)} are jointly ranked; complement of A206928.
 * @author Gregory Morse
 */
public class A206929 extends ComplementSequence {

  /** Construct the sequence. */
  public A206929() {
    super(1, Z.ONE, new A206928());
  }
}
