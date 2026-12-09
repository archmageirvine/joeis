package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160880 Regular coverings having dihedral voltage groups: see Kwak-Lee reference in A160870 for precise definition.
 * definition.
 * @author Gregory Morse
 */
public class A160880 extends LambdaSequence {

  /** Construct the sequence. */
  public A160880() {
    super(1, n -> DihedralCoverings.connected(11, Math.toIntExact(n)));
  }
}
