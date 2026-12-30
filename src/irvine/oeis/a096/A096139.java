package irvine.oeis.a096;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a045.A045917;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A096139 Number of ways to write 2*n as an ordered sum of two numbers which are prime or 1.
 * @author Gregory Morse
 */
public class A096139 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A096139() {
    super(1, new A045917(), (n, t) -> n == 1 ? Z.ONE : t.multiply2().add(Predicates.PRIME.is(2L * n - 1) ? 2 : 0).subtract(Predicates.PRIME.is(n) ? 1 : 0));
  }
}
