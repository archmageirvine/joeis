package irvine.oeis.a390;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a074.A074206;

/**
 * A390031 Number of ordered factorizations of 2*n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A390031 extends LambdaSequence {

  /** Construct the sequence. */
  public A390031() {
    this(DirectSequence.forceCreate(0, new A074206()));
  }

  private A390031(final DirectSequence a074206) {
    super(0, n -> a074206.a(Z.TWO.multiply(n)));
  }
}
