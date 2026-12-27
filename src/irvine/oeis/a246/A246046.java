package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a062.A062389;

/**
 * A246046 [Pi((n + Pi/2)/(Pi -1) - 1/2)]; complement of A062389.
 * @author Gregory Morse
 */
public class A246046 extends ComplementSequence {

  /** Construct the sequence. */
  public A246046() {
    super(1, Z.ONE, new A062389());
  }
}
