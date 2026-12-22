package irvine.oeis.a324;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A324085 Digits of one of the four 3-adic integers 3^(1/4) that is congruent to 2 mod 13.
 * @author Gregory Morse
 */
public class A324085 extends LambdaSequence {

  /** Construct the sequence. */
  public A324085() {
    this(DirectSequence.create(new A324077()));
  }

  private A324085(final DirectSequence a324077) {
    super(0, n -> {
      final Q value = new Q(a324077.a(Z.valueOf(n).add(1)).subtract(a324077.a(Z.valueOf(n))), Z.valueOf(13).pow(n));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
