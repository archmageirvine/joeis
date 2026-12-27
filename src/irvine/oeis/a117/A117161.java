package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.InvertTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A117161 Limit of columns of triangle A112682.
 * @author Gregory Morse
 */
public class A117161 extends Sequence1 {

  private final Sequence mInverse = new InvertTransform(0, new SimpleTransformSequence(1, new A117166().skip(1), Z::negate));

  @Override
  public Z next() {
    return mInverse.next();
  }
}
