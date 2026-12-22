package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A121709 Numerator of Sum/Product of first n Lucas numbers A000032[n].
 * @author Gregory Morse
 */
public class A121709 extends LambdaSequence {

  /** Construct the sequence. */
  public A121709() {
    super(1, n ->
      new Q(Integers.SINGLETON.sum(1, n, k -> Functions.FIBONACCI.z(Z.valueOf(k).subtract(1))
        .add(Functions.FIBONACCI.z(Z.valueOf(k).add(1)))), Integers.SINGLETON.product(1, n,
        k -> Functions.FIBONACCI.z(Z.valueOf(k).subtract(1)).add(Functions.FIBONACCI.z(Z.valueOf(k)
        .add(1))))).num());
  }
}
