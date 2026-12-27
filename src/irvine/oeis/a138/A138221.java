package irvine.oeis.a138;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138221 a(n) = the smallest divisor of n that is &gt;= the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A138221 extends LambdaSequence {

  protected A138221(final boolean upper) {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      final int k = Arrays.binarySearch(d, Z.valueOf(d.length));
      return d[k >= 0 ? k : -k - (upper ? 1 : 2)];
    });
  }

  /** Construct the sequence. */
  public A138221() {
    this(true);
  }
}
