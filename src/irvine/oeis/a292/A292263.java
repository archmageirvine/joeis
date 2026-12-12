package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a252.A252463;

/**
 * A292263 a(n) = A292264(A243071(n)).
 * @author Gregory Morse
 */
public class A292263 extends CachedSequence {

  private final DirectSequence mShift = DirectSequence.create(new A252463());

  /** Construct the sequence. */
  public A292263() {
    super(1);
  }

  @Override
  protected Z compute(final Z n) {
    if (n.compareTo(Z.TWO) <= 0) {
      return n.subtract(1);
    }
    final int r = n.mod(Z.valueOf(6)).intValueExact();
    return a(mShift.a(n)).multiply2().add(r == 1 || r == 5 ? 1 : 0);
  }
}
