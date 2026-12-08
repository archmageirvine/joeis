package irvine.oeis.a200;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a181.A181391;

/**
 * A200780 a(n) = number of i in the range 1 &lt;= i &lt;= n such that b(i)=b(n), where b is the sequence A181391 taken with offset 1.
 * taken with offset 1.
 * @author Gregory Morse
 */
public class A200780 extends AbstractSequence {

  /** Construct the sequence. */
  public A200780() {
    super(1);
  }

  private final Sequence mA = new A181391();
  private final Map<Z, Z> mCounts = new HashMap<>();
  @Override
  public Z next() {
    return mCounts.merge(mA.next(), Z.ONE, Z::add);
  }
}
