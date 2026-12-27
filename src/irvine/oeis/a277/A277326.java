package irvine.oeis.a277;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a260.A260443;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A277326 LCM of nonzero coefficients of the n-th Stern polynomial.
 * @author Gregory Morse
 */
public class A277326 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A277326() {
    super(0, new A260443(), t -> {
      final FactorSequence fs = Jaguar.factor(t);
      Z lcm = Z.ONE;
      for (final Z p : fs.toZArray()) {
        lcm = lcm.lcm(fs.getExponent(p));
      }
      return lcm;
    });
  }
}
