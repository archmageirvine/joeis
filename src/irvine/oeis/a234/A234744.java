package irvine.oeis.a234;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a235.A235199;

/**
 * A234744 Multiplicative permutation of integers: a(n) = A234840(A235199(n)).
 * @author Gregory Morse
 */
public class A234744 extends LambdaSequence {

  /** Construct the sequence. */
  public A234744() {
    this(DirectSequence.create(new A234840()), DirectSequence.create(new A235199()));
  }

  private A234744(final DirectSequence a234840, final DirectSequence a235199) {
    super(0, n -> a234840.a(a235199.a(Z.valueOf(n))));
  }
}
