package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.InverseSequence;
import irvine.oeis.a095.A095955;
import irvine.oeis.a096.A096860;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A373739 a(n) is the smallest number that is in a cycle of length n when iterating x &lt;- phi(sigma(x)).
 * @author Gregory Morse
 */
public class A373739 extends InverseSequence {

  /** Construct the sequence. */
  public A373739() {
    super(1, new TupleTransformSequence(1, (n, s) -> s[1].isZero() ? s[0] : Z.ZERO, "", new A095955(), new A096860()));
  }
}
