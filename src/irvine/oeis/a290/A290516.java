package irvine.oeis.a290;

import irvine.math.group.SubspaceDecompositions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A290516 Number of diagonalizable n X n matrices over GF(3).
 * @author Gregory Morse
 */
public class A290516 extends Sequence0 {

  private final SubspaceDecompositions mDecompositions = new SubspaceDecompositions(3);
  private int mN = -1;

  @Override
  public Z next() {
    return mDecompositions.count(++mN, 3, false);
  }
}
