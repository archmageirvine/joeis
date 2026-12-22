package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a234.A234840;

/**
 * A235047 Permutation of nonnegative integers: a(n) = A235199(A234840(n+1)-1).
 * @author Gregory Morse
 */
public class A235047 extends LambdaSequence {

  /** Construct the sequence. */
  public A235047() {
    this(DirectSequence.create(new A234840()), DirectSequence.create(new A235199()));
  }

  private A235047(final DirectSequence a234840, final DirectSequence a235199) {
    super(0, n -> a235199.a(a234840.a(Z.valueOf(n).add(1)).subtract(1)));
  }
}
