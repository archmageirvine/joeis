package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A138881 Array read by rows: row n lists divisors of n-th positive triangular number A000217(n).
 * @author Gregory Morse
 */
public class A138881 extends DivisorRows {

  /** Construct the sequence. */
  public A138881() {
    super(1, 1, n -> divisors(Z.valueOf(n).multiply(n + 1).divide2()));
  }
}
