package irvine.oeis.a091;

import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.HararyMultiply;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A091511 Number of n X n X n 3-D matrices over symbol set {1,...,n} equivalent under any permutation of rows, columns, stacks or the symbol set.
 * @author Gregory Morse
 */
public class A091511 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final CycleIndex s = SymmetricGroup.create(mN).cycleIndex();
    return s.op(HararyMultiply.OP, s).op(HararyMultiply.OP, s).deBruijn(s);
  }
}
