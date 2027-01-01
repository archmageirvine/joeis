package irvine.oeis.a331;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331694 For any n &gt; 0, let d_1, ..., d_k be the divisors of n, in ascending order; set e_0 = 0 and for i = 1..k, if e_{i-1} &gt;= d_i then set e_i = e_{i-1} - d_i else set e_i = e_{i-1} + d_i; a(n) = e_k.
 * @author Gregory Morse
 */
public class A331694 extends LambdaSequence {

  /** Construct the sequence. */
  public A331694() {
    super(1, n -> {
      Z e = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        e = e.compareTo(d) >= 0 ? e.subtract(d) : e.add(d);
      }
      return e;
    });
  }
}
