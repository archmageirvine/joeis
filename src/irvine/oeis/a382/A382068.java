package irvine.oeis.a382;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A382068 Array read by ascending antidiagonals: A(n,m) is obtained by concatenating the digits of floor(n/m) with those of its fractional part up to the digits of the first period, where the leading and trailing 0's are omitted.
 * @author Gregory Morse
 */
public class A382068 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A382068() {
    super(1, 1, 1, 1, (n, k) -> {
      Z t = Z.valueOf(n / k);
      final BitSet seen = new BitSet();
      int r = n % k;
      while (r != 0 && !seen.get(r)) {
        seen.set(r);
        final long d = 10L * r;
        t = t.multiply(10).add(d / k);
        r = (int) (d % k);
      }
      return t;
    });
  }
}
