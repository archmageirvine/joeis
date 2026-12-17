package irvine.oeis.a156;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A156822 Prime factors of 17! listed with multiplicity.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A156822 extends FiniteSequence {

  /** Construct the sequence. */
  public A156822() {
    super(1, FINITE, new Z[0]);
    final FactorSequence fs = Jaguar.factor(Functions.FACTORIAL.z(17));
    for (final Z p : fs.toZArray()) {
      for (int k = 0; k < fs.getExponent(p); ++k) {
        add(p);
      }
    }
  }
}
