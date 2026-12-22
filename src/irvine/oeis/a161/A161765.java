package irvine.oeis.a161;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000120;

/**
 * A161765 a(n) is the smallest multiple of {the number of 1's in the binary representation of n} that is &gt;= n.
 * @author Gregory Morse
 */
public class A161765 extends LambdaSequence {

  /** Construct the sequence. */
  public A161765() {
    this(DirectSequence.create(new A000120()));
  }

  private A161765(final DirectSequence a000120) {
    super(1, n -> a000120.a(Z.valueOf(n)).multiply(new Q(n, a000120.a(Z.valueOf(n))).ceiling()));
  }
}
