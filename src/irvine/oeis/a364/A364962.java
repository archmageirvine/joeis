package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A364962 Odd numbers k such that A005941(k) is either k itself or its descendant in Doudna-tree, A005940.
 * @author Gregory Morse
 */
public class A364962 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A364962() {
    super(1, 1, new LambdaSequence(1, Z::valueOf), v -> {
      if (v.isEven()) {
        return false;
      }
      final Z rank = DoudnaTree.rank(v);
      return DoudnaTree.prefixLength(rank, rank.add(1)) == rank.bitLength();
    });
  }
}
