package irvine.oeis.a309;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a296.A296239;

/**
 * A309416 a(n) = Sum_{k &gt; 0} d^k(n), where d^k corresponds to the k-th iterate of A296239.
 * @author Gregory Morse
 */
public class A309416 extends AbstractSequence {

  private final DirectSequence mMap = DirectSequence.create(new A296239());
  private long mN = -1;

  /** Construct the sequence. */
  public A309416() {
    super(0);
  }

  @Override
  public Z next() {
    Z result = Z.ZERO;
    Z v = Z.valueOf(++mN);
    while (!v.isZero()) {
      v = mMap.a(v);
      result = result.add(v);
    }
    return result;
  }
}
