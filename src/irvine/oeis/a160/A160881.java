package irvine.oeis.a160;

import irvine.oeis.LambdaSequence;

/**
 * A160881 Regular coverings having dihedral voltage groups (see Kwak-Lee reference for precise definition).
 * @author Gregory Morse
 */
public class A160881 extends LambdaSequence {

  /** Construct the sequence. */
  public A160881() {
    super(1, n -> DihedralCoverings.all(4, Math.toIntExact(n)));
  }
}
