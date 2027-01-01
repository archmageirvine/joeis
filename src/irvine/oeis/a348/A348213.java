package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A348213 a(n) is the number of iterations that n requires to reach a fixed point under the map x -&gt; A348158(x).
 * @author Gregory Morse
 */
public class A348213 extends Sequence1 {

  private final DirectSequence mMap;
  private final boolean mSum;
  private long mN = 0;

  protected A348213(final DirectSequence map, final boolean sum) {
    mMap = map;
    mSum = sum;
  }

  /** Construct the sequence. */
  public A348213() {
    this(new A348158(), false);
  }

  @Override
  public Z next() {
    Z result = Z.ZERO;
    Z v = Z.valueOf(++mN);
    while (true) {
      final Z t = mMap.a(v);
      if (t.equals(v)) {
        return result;
      }
      result = result.add(mSum ? t : Z.ONE);
      v = t;
    }
  }
}
