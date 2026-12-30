package irvine.oeis.a284;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a001.A001055;
import irvine.oeis.a052.A052409;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A284639 Number of ways to write n &gt; 1 as a power of a product n = (x_1*..*x_k)^y, where y &gt;= 1, x_i &gt; 1, and x_i &lt;= x_j for i &lt; j.
 * @author Gregory Morse
 */
public class A284639 extends SingleTransformSequence {

  private A284639(final A001055 count) {
    super(2, (e, n) -> Integers.SINGLETON.sumdiv(e,
      d -> count.a(Z.valueOf(n).root(d))), new A052409());
  }

  /** Construct the sequence. */
  public A284639() {
    this(new A001055());
  }
}
