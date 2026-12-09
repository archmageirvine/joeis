package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366879 a(n) = A326938(A163511(n)), where A326938 is the Dirichlet inverse of the sum of divisors d of n such that n/d is odd.
 * that n/d is odd.
 * @author Gregory Morse
 */
public class A366879 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366879() {
    super(0, new A163511(), new MultiplicativeSequence(1, (p, e) -> p.equals(Z.TWO) ? (e == 1 ? Z.TWO.negate() : Z.ZERO) : e == 1 ? p.add(1).negate() : e == 2 ? p : Z.ZERO)::a);
  }
}
