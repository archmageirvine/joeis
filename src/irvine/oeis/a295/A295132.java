package irvine.oeis.a295;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005043;

/**
 * A295132 a(n) = (2/n)*Sum_{k=1..n} (2k+1)*M(k)^2 where M(k) is the Motzkin number A001006(k).
 * @author Gregory Morse
 */
public class A295132 extends LambdaSequence {

  /** Construct the sequence. */
  public A295132() {
    this(DirectSequence.forceCreate(0, new A005043()));
  }

  private A295132(final DirectSequence a005043) {
    super(1, n -> {
      final Q value = new Q(a005043.a(Z.valueOf(n).add(1)).multiply(2)).multiply(new Q(Z.valueOf(6)).add(new Q(6, n))
        .multiply(a005043.a(Z.valueOf(n))).add(new Q(Z.valueOf(2)).add(new Q(1, n))
        .multiply(a005043.a(Z.valueOf(n).add(1)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
