package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a061.A061602;
import irvine.oeis.a163.A163576;

/**
 * A214285 List of amicable sums-of-factorial-of-digits pairs (A,B): A equals the sum of the factorials of B's digits in base 10, and vice versa.
 * @author Georg Fischer, Gregory Morse
 */
public class A214285 extends FiniteSequence {

  /** Construct the sequence. */
  public A214285() {
    super(1, FINITE, new Z[0]);
    final A061602 f = new A061602();
    for (final int n : A163576.factorialSums()) {
      final Z a = Z.valueOf(n);
      final Z b = f.a(n);
      if (a.compareTo(b) < 0 && f.a(b).equals(a)) {
        add(a);
        add(b);
      }
    }
  }
}
