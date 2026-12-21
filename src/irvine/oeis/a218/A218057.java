package irvine.oeis.a218;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a052.A052928;
import irvine.oeis.a109.A109613;

/**
 * A218057 a(n) = (b(n)+1)^b(n+1) + b(n+2)^(b(n+1)+1)/2, where b(n) = [n/2]*2 = A052928(n) =(0,0,2,2,4,4,...), even numbers repeated.
 * @author Gregory Morse
 */
public class A218057 extends LambdaSequence {

  /** Construct the sequence. */
  public A218057() {
    this(DirectSequence.forceCreate(0, new A052928()), DirectSequence.create(new A109613()));
  }

  private A218057(final DirectSequence a052928, final DirectSequence a109613) {
    super(0, n -> {
      final Q value = new Q(a109613.a(Z.valueOf(n)).pow(a052928.a(Z.valueOf(n).add(1)))).add(new Q(a052928.a(Z.valueOf(n)
        .add(2)).pow(a109613.a(Z.valueOf(n).add(1))), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
