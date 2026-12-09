package irvine.oeis.a366;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366803 Dirichlet convolution of Liouville's lambda with A342001 applied to Doudna sequence: a(n) = A347395(A005940(1+n)).
 * A347395(A005940(1+n)).
 * @author Gregory Morse
 */
public class A366803 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366803() {
    super(0, new A005940(), v -> {
      Z total = Z.ZERO;
      for (final Z d : Jaguar.factor(v).divisors()) {
        final Z k = v.divide(d);
        total = total.add(Functions.ARD.z(k).divide(k.divide(Functions.RAD.z(k))).multiply(Functions.LIOUVILLE_LAMBDA.z(d)));
      }
      return total;
    });
  }
}
