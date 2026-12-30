package irvine.oeis.a351;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351089 Number of iterations of map x -&gt; A003415(x) needed to reach a number &gt;= A276086(n), when starting from x = n, or -1 if such number is never reached.
 * @author Gregory Morse
 */
public class A351089 extends LambdaSequence {

  /** Construct the sequence. */
  public A351089() {
    super(0, n -> {
      final Z target = Functions.PRIMORIAL_BASE_EXP.z(n);
      final HashSet<Z> seen = new HashSet<>();
      Z x = Z.valueOf(n);
      while (x.compareTo(target) < 0) {
        if (x.isZero() || !seen.add(x)) {
          return Z.NEG_ONE;
        }
        x = Functions.ARD.z(x);
      }
      return Z.valueOf(seen.size());
    });
  }
}
