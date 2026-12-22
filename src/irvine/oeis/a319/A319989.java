package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a252.A252463;
import irvine.oeis.a303.A303757;

/**
 * A319989 a(n) = A303757(A252463(n)).
 * @author Gregory Morse
 */
public class A319989 extends LambdaSequence {

  /** Construct the sequence. */
  public A319989() {
    this(DirectSequence.create(new A252463()), DirectSequence.forceCreate(1, new A303757()));
  }

  private A319989(final DirectSequence a252463, final DirectSequence a303757) {
    super(1, n -> a303757.a(a252463.a(Z.valueOf(n))));
  }
}
