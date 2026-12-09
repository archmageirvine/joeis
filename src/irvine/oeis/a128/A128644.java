package irvine.oeis.a128;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.group.SquarefreeGroupCount;
import irvine.math.z.Z;
import irvine.oeis.a037.A037144;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A128644 Number of groups of order A037144(n).
 * @author Gregory Morse
 */
public class A128644 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A128644() {
    super(new A037144(), A128644::count);
  }

  private static Z count(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    final long multiplicity = fs.bigOmega();
    if (multiplicity == primes.length) {
      return SquarefreeGroupCount.count(primes);
    }
    if (primes.length == 1) {
      return multiplicity == 2 ? Z.TWO : Z.FIVE;
    }
    final Z p = fs.getExponent(primes[0]) == 2 ? primes[0] : primes[1];
    final Z q = p.equals(primes[0]) ? primes[1] : primes[0];
    // Classification of groups of order p^2*q for distinct primes p and q.
    final Z qm1 = q.subtract(1);
    if (q.equals(Z.TWO) || p.equals(Z.TWO) && q.equals(Z.THREE) || qm1.mod(p.square()).isZero()) {
      return Z.FIVE;
    }
    if (qm1.mod(p).isZero()) {
      return Z.FOUR;
    }
    if (p.mod(q).equals(Z.ONE)) {
      return q.add(9).divide2();
    }
    return p.add(1).mod(q).isZero() ? Z.THREE : Z.TWO;
  }
}
