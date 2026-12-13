package irvine.oeis.a325;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325566 a(n) is the largest divisor d of n such that A048720(A065621(d),n/d) = n.
 * @author Gregory Morse
 */
public class A325566 extends LambdaSequence {

  static Z largest(final Z n, final boolean proper) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    for (int k = d.length - (proper ? 2 : 1); k > 0; --k) {
      if (A325565.matches(n, d[k])) {
        return d[k];
      }
    }
    return Z.ONE;
  }

  /** Construct the sequence. */
  public A325566() {
    super(1, n -> largest(Z.valueOf(n), false));
  }
}
