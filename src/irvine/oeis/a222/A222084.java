package irvine.oeis.a222;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A222084 Number of the least divisors of n whose LCM is equal to n.
 * @author Gregory Morse
 */
public class A222084 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param sum sum the divisors instead of counting them
   */
  protected A222084(final boolean sum) {
    super(1, n -> {
      Z lcm = Z.ONE;
      Z res = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        res = res.add(sum ? d : Z.ONE);
        lcm = lcm.lcm(d);
        if (lcm.equals(Z.valueOf(n))) {
          break;
        }
      }
      return res;
    });
  }

  /** Construct the sequence. */
  public A222084() {
    this(false);
  }
}
