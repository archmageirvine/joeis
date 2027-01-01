package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a111.A111234;

/**
 * A308190 Number of steps to reach 5 when iterating x -&gt; A111234(x) starting at x=n.
 * @author Gregory Morse
 */
public class A308190 extends AbstractSequence {

  private final DirectSequence mMap = DirectSequence.create(new A111234());
  private long mN = 4;

  /** Construct the sequence. */
  public A308190() {
    super(5);
  }

  @Override
  public Z next() {
    Z result = Z.ZERO;
    Z v = Z.valueOf(++mN);
    while (!Z.FIVE.equals(v)) {
      v = mMap.a(v);
      result = result.add(1);
    }
    return result;
  }
}
