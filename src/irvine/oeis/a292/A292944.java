package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;

/**
 * A292944 a(n) = A292272(A004754(n)) - 2*A053644(n).
 * @author Gregory Morse
 */
public class A292944 extends LambdaSequence {

  /** Construct the sequence. */
  public A292944() {
    this(new A292943(), new A005940());
  }

  private A292944(final A292943 value, final A005940 doudna) {
    super(0, n -> value.a(doudna.a(DoudnaTree.mirror(Z.valueOf(n)).add(1))));
  }
}
