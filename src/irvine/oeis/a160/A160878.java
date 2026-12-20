package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160878 Regular coverings having dihedral voltage groups: see Kwak-Lee reference in A160870 for precise definition.
 * @author Gregory Morse
 */
public class A160878 extends LambdaSequence {

  /** Construct the sequence. */
  public A160878() {
    super(1, n -> DihedralCoverings.connected(9, Math.toIntExact(n)));
  }
}
