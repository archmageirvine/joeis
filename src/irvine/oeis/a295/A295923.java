package irvine.oeis.a295;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a001.A001055;
import irvine.oeis.a052.A052409;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A295923 Number of twice-factorizations of n where the first factorization is constant, i.e., type (P,R,P).
 * @author Gregory Morse
 */
public class A295923 extends SingleTransformSequence {

  private A295923(final A001055 count) {
    super(1, (e, n) -> n == 1 ? Z.ONE : Integers.SINGLETON.sumdiv(e,
      d -> count.a(Z.valueOf(n).root(d)).pow(d)), new A052409());
  }

  /** Construct the sequence. */
  public A295923() {
    this(new A001055());
  }
}
