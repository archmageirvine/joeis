package irvine.oeis.a333;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333838 a(n) is the greatest integer q &lt;= n such that for some r &gt;= q, phi(q) + phi(r) = 2*n.
 * @author Gregory Morse
 */
public class A333838 extends LambdaSequence {

  /** Construct the sequence. */
  public A333838() {
    super(1, n -> {
      for (long q = n; q > 0; --q) {
        final TreeSet<Z> inv = InverseEuler.inversePhi(2 * n - Functions.PHI.l(q));
        if (!inv.isEmpty() && inv.last().compareTo(Z.valueOf(q)) >= 0) {
          return Z.valueOf(q);
        }
      }
      return Z.ZERO;
    });
  }
}
