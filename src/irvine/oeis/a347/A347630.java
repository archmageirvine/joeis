package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000700;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A347630 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) is the number of partitions of n^k into distinct odd parts.
 * @author Gregory Morse
 */
public class A347630 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A347630() {
    this(DirectSequence.forceCreate(0, new A000700()));
  }

  private A347630(final DirectSequence seq) {
    super(0, 0, 0, -1, (n, k) -> seq.a(Z.valueOf(n).pow(k)));
  }
}
