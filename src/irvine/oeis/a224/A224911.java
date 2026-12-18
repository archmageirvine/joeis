package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a190.A190339;

/**
 * A224911 Greatest prime dividing A190339(n).
 * @author Georg Fischer
 */
public class A224911 extends LambdaSequence {

  private static final A190339 DEN = new A190339();

  /** Construct the sequence. */
  public A224911() {
    super(0, n -> Functions.GPF.z(DEN.a(n)));
  }
}
