package irvine.oeis.a283;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a013.A013929;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A283919 The smallest square referenced in A013929 (Numbers that are not squarefree).
 * @author Gregory Morse
 */
public class A283919 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A283919() {
    super(1, new A013929(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        if (fs.getExponent(p) > 1) {
          return p.square();
        }
      }
      throw new IllegalStateException();
    });
  }
}
