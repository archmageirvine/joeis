package irvine.oeis.a241;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a003.A003849;
import irvine.oeis.a245.A245921;

/**
 * A241422 Limit-reverse of the infinite Fibonacci word A003849 with first term as initial block.
 * @author Gregory Morse
 */
public class A241422 extends LambdaSequence {

  /** Construct the sequence. */
  public A241422() {
    this(DirectSequence.forceCreate(0, new A003849()), DirectSequence.forceCreate(0, new A245921()));
  }

  private A241422(final DirectSequence a003849, final DirectSequence a245921) {
    super(0, n -> a003849.a(a245921.a(Z.valueOf(n)).subtract(n)));
  }
}
