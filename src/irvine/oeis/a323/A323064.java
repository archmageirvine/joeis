package irvine.oeis.a323;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A323064 Squares whose binary complement (A035327) is a cube.
 * @author Gregory Morse
 */
public class A323064 extends FilterSequence {

  /** Construct the sequence. */
  public A323064() {
    super(1, new A000290(), n -> Predicates.CUBE.is(Z.ONE.shiftLeft(n.bitLength()).subtract(1).subtract(n)));
  }
}
