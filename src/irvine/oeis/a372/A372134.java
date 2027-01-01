package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a064.A064839;
import irvine.oeis.a181.A181819;

/**
 * A372134 Prime shadows (A181819) linearly transformed to generate odd numbers, multiplied by 2^(A064839 - 1).
 * @author Gregory Morse
 */
public class A372134 extends Sequence1 {

  private final A181819 mShadow = new A181819();
  private final A064839 mPosition = new A064839();

  @Override
  public Z next() {
    return mShadow.next().multiply2().subtract(3).shiftLeft(mPosition.next().longValueExact() - 1);
  }
}
