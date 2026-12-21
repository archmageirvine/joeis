package irvine.oeis.a279;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A279787 Twice-partitioned numbers where the first partition is constant.
 * @author Gregory Morse
 */
public class A279787 extends LambdaSequence {

  /** Construct the sequence. */
  public A279787() {
    super(0, n -> n == 0 ? Z.ONE : Integers.SINGLETON.sumdiv(n, d -> Functions.PARTITIONS.z(n / d)
            .pow(d)));
  }
}
