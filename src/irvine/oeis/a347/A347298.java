package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a377.A377912;

/**
 * A347298 Numbers that contain an even digit d immediately followed by a digit &lt;= d.
 * @author Gregory Morse
 */
public class A347298 extends ComplementSequence {

  /** Construct the sequence. */
  public A347298() {
    super(1, Z.ONE, new A377912());
  }
}
