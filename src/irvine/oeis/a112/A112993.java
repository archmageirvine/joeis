package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A112993 Exclusionary cubes: cubes of the terms in A112994.
 * @author Georg Fischer
 */
public class A112993 extends FiniteSequence {

  /** Construct the sequence. */
  public A112993() {
    super(1, FINITE, new Z[0]);
    for (final Z n : new A112994().getInitTerms()) {
      add(n.pow(3));
    }
  }
}
