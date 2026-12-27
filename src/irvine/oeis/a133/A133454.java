package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002182;

/**
 * A133454 Chain of 6 highly composite numbers generated when subject to the recurrence relation tau(a(n+1)) = a(n), with a(0)=3, where tau(n) is the number-of-divisors function A000005(n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A133454 extends FiniteSequence {

  /** Construct the sequence. */
  public A133454() {
    super(1, FINITE, new Z[0]);
    final A002182 records = new A002182();
    Z t = Z.THREE;
    for (int k = 0; k < 6; ++k) {
      Z next;
      do {
        next = records.next();
      } while (!Functions.SIGMA0.z(next).equals(t));
      add(next);
      t = next;
    }
  }
}
