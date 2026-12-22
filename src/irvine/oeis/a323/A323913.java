package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a083.A083254;

/**
 * A323913 Sum of A083254 (2*phi(n) - n) and its Dirichlet inverse.
 * @author Gregory Morse
 */
public class A323913 extends LambdaSequence {

  /** Construct the sequence. */
  public A323913() {
    this(DirectSequence.create(new A083254()), DirectSequence.forceCreate(1, new A323912()));
  }

  private A323913(final DirectSequence a083254, final DirectSequence a323912) {
    super(1, n -> a083254.a(Z.valueOf(n)).add(a323912.a(Z.valueOf(n))));
  }
}
