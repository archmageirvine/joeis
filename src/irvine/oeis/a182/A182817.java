package irvine.oeis.a182;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a018.A018252;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A182817 Number of elements k in Z/mZ such that k^m=k, for nonprime m = A018252(n).
 * @author Gregory Morse
 */
public class A182817 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A182817() {
    super(1, new A018252(), m -> {
      // Modulo each prime power dividing m, zero and the (m-1)-st roots of unity lift uniquely.
      Z count = Z.ONE;
      for (final Z p : Jaguar.factor(m).toZArray()) {
        count = count.multiply(m.subtract(1).gcd(p.subtract(1)).add(1));
      }
      return count;
    });
  }
}
