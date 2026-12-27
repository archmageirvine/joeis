package irvine.oeis.a386;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A386311 a(1) = 2, a(n+1) is the largest prime p such that b(n+1) = b(n)*(p + a(n))/(p - a(n)) is a positive integer, where b(1) = 1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A386311 extends FiniteSequence {

  /** Construct the sequence. */
  public A386311() {
    super(1, FINITE, new Z[0]);
    Z a = Z.TWO;
    Z b = Z.ONE;
    while (true) {
      add(a);
      // A prime p > a is coprime to a, hence p-a must divide 2*b.
      Z p = null;
      for (final Z d : Jaguar.factor(b.multiply2()).divisorsSorted()) {
        if (a.add(d).isPrime()) {
          p = a.add(d);
        }
      }
      if (p == null) {
        break;
      }
      b = b.multiply(p.add(a)).divide(p.subtract(a));
      a = p;
    }
  }
}
