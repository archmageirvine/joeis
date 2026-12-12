package irvine.oeis.a306;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A306933 Let k be any quadratic field such that all prime factors of n are inert in k, O_k be the corresponding ring of integers and G(n) = (O_k/nO_k)* be the multiplicative group of integers in O_k modulo n; then a(n) is the exponent of G(n).
 * @author Gregory Morse
 */
public class A306933 extends LambdaSequence {

  /** Construct the sequence. */
  public A306933() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z res = Z.ONE;
      for (final Z p : fs.toZArray()) {
        res = res.lcm(p.square().subtract(1).multiply(p.pow(fs.getExponent(p) - 1)));
      }
      return res;
    });
  }
}
