package irvine.oeis.a068;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a025.A025044;

/**
 * A068638 a(1) = 1, a(n) = smallest distinct composite number such that a(n) + a(k) is a composite number for all k = 1 to n.
 *
 * @author Georg Fischer
 */
public class A068638 extends LambdaSequence {

  private static final A025044 A = new A025044();

  /** Construct the sequence. */
  public A068638() {
    super(1, n -> A.a(n + 1));
  }
}
