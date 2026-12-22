package irvine.oeis.a338;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A338939 a(n) is the number of partitions n = a + b such that a*b is a perfect square.
 * @author Gregory Morse
 */
public class A338939 extends LambdaSequence {

  /** Construct the sequence. */
  public A338939() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(), i -> ((Z.TWO.multiply(i)
        .compareTo(Z.valueOf(n)) <= 0) && Z.valueOf(n).subtract(i)
        .multiply(i).isSquare()) ? Z.ONE : Z.ZERO));
  }
}
