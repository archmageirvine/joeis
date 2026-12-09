package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160876 Regular coverings having dihedral voltage groups: see Kwak-Lee reference in A160870 for precise definition.
 * definition.
 * @author Gregory Morse
 */
public class A160876 extends LambdaSequence {

  /** Construct the sequence. */
  public A160876() {
    super(1, n -> DihedralCoverings.connected(7, Math.toIntExact(n)));
  }
}
