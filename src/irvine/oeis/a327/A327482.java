package irvine.oeis.a327;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.DivisorRows;

/**
 * A327482 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n with mean d = A027750(n, k).
 * @author Gregory Morse
 */
public class A327482 extends DivisorRows {

  /** Construct the sequence. */
  public A327482() {
    this(new A008284());
  }

  private A327482(final A008284 partitions) {
    super(1, 1, n -> Arrays.stream(divisors(n)).map(d -> partitions.a(n, n / d.longValueExact())).toArray(Z[]::new));
  }
}
