package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a307.A307390;

/**
 * A109274 Numbers k such that k+1 is prime, 2k+1 composite.
 * @author Gregory Morse
 */
public class A109274 extends LambdaSequence {

  /** Construct the sequence. */
  public A109274() {
    this(DirectSequence.forceCreate(1, new A307390()));
  }

  private A109274(final DirectSequence a307390) {
    super(1, n -> a307390.a(Z.valueOf(n)).subtract(1));
  }
}
