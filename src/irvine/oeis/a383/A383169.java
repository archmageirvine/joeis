package irvine.oeis.a383;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A383169 Triangle T(n,k) read by rows: For closed chains of j identical regular polygons with connecting inner vertices lying n vertices apart, the n-th row lists the possible j in descending order; n&gt;=0, 1&lt;=k&lt;=d(8+4n).
 * @author Gregory Morse
 */
public class A383169 extends DivisorRows {

  /** Construct the sequence. */
  public A383169() {
    super(1, 0, n -> Arrays.stream(reverse(divisors(8 + 4 * n))).map(d -> d.add(2)).toArray(Z[]::new));
  }
}
