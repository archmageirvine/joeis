package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367469 a(n) is the total number of movable letters in all members of the partitions of [n].
 * @author Gregory Morse
 */
public class A367469 extends LambdaSequence {

  /** Construct the sequence. */
  public A367469() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(2).multiply(n).subtract(1).multiply(Functions.BELL.z(n)), 2)
        .subtract(new Q(Functions.BELL.z(Z.valueOf(n).add(1)), 2))
        .add(new Q(Functions.BELL.z(Z.valueOf(n).subtract(1)), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
