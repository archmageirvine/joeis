package irvine.oeis.a335;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a013.A013929;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A335234 Number of partitions of k_n into two parts (s,t) such that k_n | s*t, where k_n is the n-th nonsquarefree number (A013929).
 * @author Gregory Morse
 */
public class A335234 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A335234() {
    super(1, new A013929(), n -> {
      // n divides s(n-s) iff s is a multiple of the product of p^ceil(e/2).
      final FactorSequence fs = Jaguar.factor(n);
      Z count = Z.ONE;
      for (final Z p : fs.toZArray()) {
        count = count.multiply(p.pow(fs.getExponent(p) / 2));
      }
      return count.divide2();
    });
  }
}
