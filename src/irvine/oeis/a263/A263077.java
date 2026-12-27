package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence1;

/**
 * A263077 a(n) = greatest k where A155043(k) &lt; A155043(n).
 * @author Gregory Morse
 */
public class A263077 extends Sequence1 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();
  private final DirectSequence mMax = DirectSequence.create(0, new A263082());
  private int mN;

  @Override
  public Z next() {
    return mMax.a(mTree.depth(++mN) - 1);
  }
}
