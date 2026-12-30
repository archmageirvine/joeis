package irvine.oeis.a079;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A079243 Number of isomorphism classes of associative non-commutative non-anti-associative anti-commutative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079243 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    // One rectangular band per ordered factorization (see A079242).
    return ++mN < 2 ? Z.ZERO : Functions.SIGMA0.z(mN);
  }
}
