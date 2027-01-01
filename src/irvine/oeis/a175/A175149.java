package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A175149 A positive integer n is included if (d(n),d(n+1),d(n+2)) is a permutation of three integers in arithmetic progression, where d(n) = the number of divisors of n.
 * @author Gregory Morse
 */
public class A175149 extends FilterSequence {

  /** Construct the sequence. */
  public A175149() {
    super(1, new A000027(), n -> {
      final long a = Functions.SIGMA0.l(n);
      final long b = Functions.SIGMA0.l(n.add(1));
      final long c = Functions.SIGMA0.l(n.add(2));
      return a + b == 2 * c || a + c == 2 * b || b + c == 2 * a;
    });
  }
}
