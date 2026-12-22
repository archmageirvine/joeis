package irvine.oeis.a180;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a000.A000111;
import irvine.oeis.a070.A070750;

/**
 * A180418 a(n) = ( A000111(p) -(-1)^((p-1)/2) )/p, where p = prime(n).
 * @author Gregory Morse
 */
public class A180418 extends LambdaSequence {

  /** Construct the sequence. */
  public A180418() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(0, new A000111()), DirectSequence.forceCreate(1, new A070750()));
  }

  private A180418(final DirectSequence a000040, final DirectSequence a000111, final DirectSequence a070750) {
    super(2, n -> {
      final Q value = new Q(a000111.a(a000040.a(Z.valueOf(n))).subtract(a070750.a(Z.valueOf(n))),
        a000040.a(Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
