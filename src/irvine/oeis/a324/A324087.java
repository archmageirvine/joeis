package irvine.oeis.a324;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A324087 Digits of one of the four 3-adic integers 3^(1/4) that is congruent to 10 mod 13.
 * @author Gregory Morse
 */
public class A324087 extends LambdaSequence {

  /** Construct the sequence. */
  public A324087() {
    this(DirectSequence.create(new A324083()));
  }

  private A324087(final DirectSequence a324083) {
    super(0, n -> {
      final Q value = new Q(a324083.a(Z.valueOf(n).add(1)).subtract(a324083.a(Z.valueOf(n))), Z.valueOf(13).pow(n));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
