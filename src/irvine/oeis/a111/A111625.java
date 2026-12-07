package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A111625 n divided by the second lower diagonal of A109626 &amp; 3/2 -&gt; 2.
 * @author Gregory Morse
 */
public class A111625 extends AbstractSequence {

  /** Construct the sequence. */
  public A111625() {
    super(1);
  }

  private final Sequence mA = new A111624();
  private long mN = 2;
  @Override
  public Z next() {
    final Z divisor = mA.next();
    return divisor.add(++mN - 1).divide(divisor);
  }
}
