package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a014.A014148;

/**
 * A122382 Primes of the form Sum[ Sum[ Prime[k], {k,1,m} ], {m,1,n} ] = A014148[n].
 * @author Gregory Morse
 */
public class A122382 extends LambdaSequence {

  /** Construct the sequence. */
  public A122382() {
    this(DirectSequence.forceCreate(1, new A014148()), DirectSequence.forceCreate(1, new A122381()));
  }

  private A122382(final DirectSequence a014148, final DirectSequence a122381) {
    super(1, n -> a014148.a(a122381.a(Z.valueOf(n))));
  }
}
