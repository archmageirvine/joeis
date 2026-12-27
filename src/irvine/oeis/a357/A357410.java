package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a132.A132186;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A357410 a(n) is the number of covering relations in the poset P of n X n idempotent matrices over GF(2) ordered by A &lt;= B if and only if AB = BA = A.
 * @author Gregory Morse
 */
public class A357410 extends PrependSequence {

  /** Construct the sequence. */
  public A357410() {
    super(new SimpleTransformSequence(1, new A132186(),
      (n, term) -> term.multiply(Z.ONE.shiftLeft(n).subtract(1)).shiftLeft(n - 1)), Z.ZERO);
  }
}
