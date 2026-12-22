package irvine.oeis.a304;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a305.A305498;

/**
 * A304274 The concatenation of the first n elements is the largest positive even number with n digits when written in base 3/2.
 * @author Gregory Morse
 */
public class A304274 extends LambdaSequence {

  /** Construct the sequence. */
  public A304274() {
    this(DirectSequence.forceCreate(1, new A305498()));
  }

  private A304274(final DirectSequence a305498) {
    super(1, n -> {
      final Q value = new Q(a305498.a(Z.valueOf(n).add(1))).subtract(new Q(3, 2).multiply(a305498.a(Z.valueOf(n))))
        .add(1);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
