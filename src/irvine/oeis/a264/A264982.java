package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.a266.A266195;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A264982 Binary width of terms produced by match-making permutation: a(n) = A070939(A266195(n)).
 * @author Gregory Morse
 */
public class A264982 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A264982() {
    super(1, new A266195(), v -> Z.valueOf(v.bitLength()));
  }
}
