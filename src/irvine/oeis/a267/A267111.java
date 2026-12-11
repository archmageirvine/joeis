package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a004.A004001;

/**
 * A267111 Permutation of natural numbers: a(1) = 1, a(A087686(n)) = 2*a(n-1), a(A088359(n)) = 1+2*a(n), where A088359 and A087686 = numbers that occur only once (resp. more than once) in A004001, the Hofstadter-Conway $10000 sequence.
 * @author Gregory Morse
 */
public class A267111 extends CachedSequence {

  /** Construct the sequence. */
  public A267111() {
    super(1);
  }

  private final A004001 mConway = new A004001();

  @Override
  protected Z compute(final Z n) {
    if (n.equals(Z.ONE)) {
      return Z.ONE;
    }
    final Z c = mConway.a(n);
    if (c.equals(mConway.a(n.subtract(1)))) {
      return a(n.subtract(c)).multiply2();
    }
    return a(c.subtract(1)).multiply2().add(1);
  }
}
