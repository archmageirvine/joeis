package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225784 Denominators of the sum of the reciprocals of the Collatz (3x+1) sequence beginning at n.
 * @author Gregory Morse
 */
public class A225784 extends LambdaSequence {

  /** Construct the sequence. */
  public A225784() {
    super(1, n -> {
      Q sum = Q.ONE;
      for (Z k = Z.valueOf(n); !k.isOne(); k = Functions.COLLATZ.z(k)) {
        sum = sum.add(new Q(Z.ONE, k));
      }
      return sum.den();
    });
  }
}
