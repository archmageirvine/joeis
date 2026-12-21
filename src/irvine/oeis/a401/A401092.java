package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000272;

/**
 * A401092 Total number of mutual visibility sets in all labeled trees on n vertices.
 * @author Gregory Morse
 */
public class A401092 extends LambdaSequence {

  /** Construct the sequence. */
  public A401092() {
    this(DirectSequence.create(new A000272()), DirectSequence.create(new A401091()));
  }

  private A401092(final DirectSequence a000272, final DirectSequence a401091) {
    super(1, n -> a401091.a(Z.valueOf(n)).add(a000272.a(Z.valueOf(n))));
  }
}
