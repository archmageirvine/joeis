package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A206910 Position of 2n+sin(n) when the sets {2k+cos(k)} and {2k+sin(k)} are jointly ranked.
 * @author Gregory Morse
 */
public class A206910 extends ComplementSequence {

  /** Construct the sequence. */
  public A206910() {
    super(1, Z.ONE, new A206909());
  }
}
