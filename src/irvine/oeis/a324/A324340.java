package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324340 a(n) = A046692(A005940(1+n)), where A005940 is the Doudna sequence and A046692 is the Dirichlet inverse of sigma function.
 * of sigma function.
 * @author Gregory Morse
 */
public class A324340 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324340() {
    super(0, new A005940(), new MultiplicativeSequence(1, (p, e) -> e == 1 ? p.add(1).negate() : e == 2 ? p : Z.ZERO)::a);
  }
}
