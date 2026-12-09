package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160888 Regular coverings having dihedral voltage groups: see Kwak-Lee reference in A160870 for precise definition.
 * definition.
 * @author Gregory Morse
 */
public class A160888 extends LambdaSequence {

  /** Construct the sequence. */
  public A160888() {
    super(1, n -> DihedralCoverings.all(11, Math.toIntExact(n)));
  }
}
