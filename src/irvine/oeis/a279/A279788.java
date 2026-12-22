package irvine.oeis.a279;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A279788 Twice partitioned numbers where the first partition is constant and the latter partitions are strict.
 * @author Gregory Morse
 */
public class A279788 extends LambdaSequence {

  /** Construct the sequence. */
  public A279788() {
    super(0, n -> n == 0 ? Z.ONE : Integers.SINGLETON.sumdiv(n,
            d -> Functions.DISTINCT_PARTITIONS.z(n / d).pow(d)));
  }
}
