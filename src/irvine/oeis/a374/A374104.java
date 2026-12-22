package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a075.A075860;

/**
 * A374104 a(n) = A075860(A075860(n) + 2) + 2.
 * @author Gregory Morse
 */
public class A374104 extends LambdaSequence {

  /** Construct the sequence. */
  public A374104() {
    this(DirectSequence.forceCreate(1, new A075860()));
  }

  private A374104(final DirectSequence a075860) {
    super(1, n -> a075860.a(a075860.a(Z.valueOf(n)).add(2)).add(2));
  }
}
