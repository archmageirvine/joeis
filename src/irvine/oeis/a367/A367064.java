package irvine.oeis.a367;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367064 Determinant of the matrix d*e/gcd(d, e)^2, where d, e run through the unitary divisors of n.
 * @author Gregory Morse
 */
public class A367064 extends LambdaSequence {

  /** Construct the sequence. */
  public A367064() {
    super(1, n -> {
      // Kronecker product of the matrices [[1,q],[q,1]] for full prime powers q.
      final Z[] powers = Jaguar.factor(n).makeUnitary().toZArray();
      Z prod = Z.ONE;
      for (final Z q : powers) {
        prod = prod.multiply(Z.ONE.subtract(q.square()));
      }
      return powers.length == 0 ? Z.ONE : prod.pow(1L << (powers.length - 1));
    });
  }
}
