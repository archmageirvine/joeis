package irvine.oeis.a354;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354512 Number of solutions m &gt;= 2 to m - gpf(m) = n, gpf = A006530.
 * @author Gregory Morse
 */
public class A354512 extends LambdaSequence {

  /** Construct the sequence. */
  public A354512() {
    super(1, n -> {
      long count = 0;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (Functions.GPF.z(p.add(n)).equals(p)) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
