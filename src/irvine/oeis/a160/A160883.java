package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160883 Regular coverings having dihedral voltage groups: see Kwak-Lee reference in A160870 for precise definition.
 * definition.
 * @author Gregory Morse
 */
public class A160883 extends LambdaSequence {

  /** Construct the sequence. */
  public A160883() {
    super(1, n -> DihedralCoverings.all(6, Math.toIntExact(n)));
  }
}
