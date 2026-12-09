package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160885 Regular coverings having dihedral voltage groups: see Kwak-Lee reference in A160870 for precise definition.
 * definition.
 * @author Gregory Morse
 */
public class A160885 extends LambdaSequence {

  /** Construct the sequence. */
  public A160885() {
    super(1, n -> DihedralCoverings.all(8, Math.toIntExact(n)));
  }
}
