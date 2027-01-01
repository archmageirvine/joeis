package irvine.oeis.a371;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a013.A013929;

/**
 * A371601 Nonsquarefree numbers whose largest nonunitary prime divisor is smaller than their smallest unitary prime divisor, if it exists.
 * @author Gregory Morse
 */
public class A371601 extends FilterSequence {

  /** Construct the sequence. */
  public A371601() {
    super(1, new A013929(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      boolean unitary = false;
      for (final Z p : fs.toZArray()) {
        if (fs.getExponent(p) == 1) {
          unitary = true;
        } else if (unitary) {
          return false;
        }
      }
      return true;
    });
  }
}
