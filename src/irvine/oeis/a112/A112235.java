package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A112235 Complement of A112234.
 * @author Gregory Morse
 */
public class A112235 extends ComplementSequence {

  /** Construct the sequence. */
  public A112235() {
    super(1, Z.ONE, new A112234());
  }
}
