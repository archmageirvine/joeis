package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A269362 Least monotonic left inverse of A269389.
 * @author Gregory Morse
 */
public class A269362 extends LambdaSequence {

  /** Construct the sequence. */
  public A269362() {
    this(DirectSequence.create(new A269849()));
  }

  private A269362(final DirectSequence a269849) {
    super(1, n -> a269849.a(Z.SIX.add(n)).subtract(6));
  }
}
