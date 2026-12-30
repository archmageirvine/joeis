package irvine.oeis.a383;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A383168 Triangle T(n,k) read by rows: For closed chains of identical regular m-gons with connecting inner vertices lying n vertices apart, the n-th row lists the possible m in ascending order; n&gt;=0, 1&lt;=k&lt;=d(8+4n).
 * @author Gregory Morse
 */
public class A383168 extends DivisorRows {

  /** Construct the sequence. */
  public A383168() {
    super(1, 0, n -> Arrays.stream(divisors(8 + 4 * n)).map(d -> d.add(4 + 2 * n)).toArray(Z[]::new));
  }
}
