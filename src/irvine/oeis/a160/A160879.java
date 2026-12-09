package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160879 Regular coverings having dihedral voltage groups: see Kwak-Lee reference in A160870 for precise definition.
 * definition.
 * @author Gregory Morse
 */
public class A160879 extends LambdaSequence {

  /** Construct the sequence. */
  public A160879() {
    super(1, n -> DihedralCoverings.connected(10, Math.toIntExact(n)));
  }
}
