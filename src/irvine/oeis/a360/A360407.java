package irvine.oeis.a360;

import irvine.math.function.PrimorialResidues;
import irvine.oeis.triangle.PrimorialRowSequence;

/**
 * A360407 Irregular table T(n, k), n &gt;= 0, k = 0..A002110(n)-1, read by rows; for any k with primorial base expansion (d_n, ..., d_1), T(n, k) is the least number t such that t mod prime(u) = d_u for u = 1..n (where prime(u) denotes the u-th prime number).
 * @author Gregory Morse
 */
public class A360407 extends PrimorialRowSequence {

  /** Construct the sequence. */
  public A360407() {
    super(PrimorialResidues::decode);
  }
}
