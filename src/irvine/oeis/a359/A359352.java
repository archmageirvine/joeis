package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a026.A026430;

/**
 * A359352 a(n) = A026430(1 + A026430(n)).
 * @author Gregory Morse
 */
public class A359352 extends LambdaSequence {

  /** Construct the sequence. */
  public A359352() {
    this(DirectSequence.forceCreate(0, new A026430()));
  }

  private A359352(final DirectSequence a026430) {
    super(1, n -> a026430.a(a026430.a(Z.valueOf(n)).add(1)));
  }
}
