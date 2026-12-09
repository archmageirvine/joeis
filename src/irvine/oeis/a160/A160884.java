package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160884 Regular coverings having dihedral voltage groups: see Kwak-Lee reference in A160870 for precise definition.
 * definition.
 * @author Gregory Morse
 */
public class A160884 extends LambdaSequence {

  /** Construct the sequence. */
  public A160884() {
    super(1, n -> DihedralCoverings.all(7, Math.toIntExact(n)));
  }
}
