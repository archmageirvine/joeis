package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160887 Regular coverings having dihedral voltage groups: see Kwak-Lee reference in A160870 for precise definition.
 * definition.
 * @author Gregory Morse
 */
public class A160887 extends LambdaSequence {

  /** Construct the sequence. */
  public A160887() {
    super(1, n -> DihedralCoverings.all(10, Math.toIntExact(n)));
  }
}
