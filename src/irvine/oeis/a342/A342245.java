package irvine.oeis.a342;

import irvine.math.group.SubspaceDecompositions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A342245 Number of ordered pairs (S,T) of n X n idempotent matrices over GF(2) such that ST = TS = S.
 * @author Gregory Morse
 */
public class A342245 extends Sequence0 {

  private final SubspaceDecompositions mDecompositions = new SubspaceDecompositions(2);
  private int mN = -1;

  @Override
  public Z next() {
    return mDecompositions.count(++mN, 3, false);
  }
}
