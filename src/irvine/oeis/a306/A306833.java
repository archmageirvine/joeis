package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A306833 a(1) = 3; a(n+1) is the smallest k &gt; a(n) such that 2^(k-1) == 1 (mod a(n)).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A306833 extends FiniteSequence {

  /** Construct the sequence. */
  public A306833() {
    super(1, FINITE, new int[0]);
    long n = 3;
    add(Z.valueOf(n));
    while ((n & 1) != 0) {
      final long order = Functions.ORDER.l(n, 2);
      n = (1 + (n - 1) / order) * order + 1;
      add(Z.valueOf(n));
    }
  }
}
