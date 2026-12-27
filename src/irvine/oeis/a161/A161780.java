package irvine.oeis.a161;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a007.A007427;
import irvine.oeis.triangle.LambdaArray;

/**
 * A161780 Square array read by antidiagonals up. Redheffer type matrix. A007427 interleaved with k-1 zeros in the columns.
 * @author Gregory Morse
 */
public class A161780 extends LambdaArray {

  /** Construct the sequence. */
  public A161780() {
    this(DirectSequence.forceCreate(1, new A007427()));
  }

  private A161780(final DirectSequence source) {
    super(1, 1, 1, 1, (n, k) -> n == 1 ? Z.ONE : n % k == 0 ? source.a(n / k) : Z.ZERO);
  }
}
