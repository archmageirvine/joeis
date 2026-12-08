package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356320 Length of the common prefix in binary expansions of n and A332221(n) = A156552(sigma(A005940(1+n))).
 * @author Gregory Morse
 */
public class A356320 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A356320() {
    super(0, new A005940(), (n, v) -> Z.valueOf(DoudnaTree.prefixLength(Z.valueOf(n), Functions.SIGMA1.z(v))));
  }
}
