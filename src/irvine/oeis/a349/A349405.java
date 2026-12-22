package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a347.A347113;
import irvine.oeis.a348.A348784;

/**
 * A349405 a(n) = A347113(A348784(n)-1)+1.
 * @author Gregory Morse
 */
public class A349405 extends LambdaSequence {

  /** Construct the sequence. */
  public A349405() {
    this(DirectSequence.forceCreate(1, new A347113()), DirectSequence.forceCreate(1, new A348784()));
  }

  private A349405(final DirectSequence a347113, final DirectSequence a348784) {
    super(1, n -> a347113.a(a348784.a(Z.valueOf(n)).subtract(1)).add(1));
  }
}
