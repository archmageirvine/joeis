package irvine.oeis.a367;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A367069 a(n) = ((Sum_{i=1..n} A367067(i))-3)/(n+3).
 * @author Gregory Morse
 */
public class A367069 extends LambdaSequence {

  /** Construct the sequence. */
  public A367069() {
    this(DirectSequence.forceCreate(1, new A367067()));
  }

  private A367069(final DirectSequence a367067) {
    super(1, n -> {
      final Q value = new Q(Integers.SINGLETON.sum(1, n, i -> a367067.a(Z.valueOf(i))).subtract(3), Z.valueOf(n).add(3));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
