package irvine.oeis.a364;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A364571 a(n) = A297171(A163511(n)), where A297171 is the M\u00f6bius transform of the inverse permutation of A163511.
 * @author Gregory Morse
 */
public class A364571 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A364571() {
    super(0, new A163511(), v -> {
      Z total = Z.ZERO;
      for (final Z d : Jaguar.factor(v).divisors()) {
        final int mu = Functions.MOBIUS.i(d);
        if (mu != 0) {
          total = total.add(DoudnaTree.mirror(DoudnaTree.rank(v.divide(d))).multiply(mu));
        }
      }
      return total;
    });
  }
}
