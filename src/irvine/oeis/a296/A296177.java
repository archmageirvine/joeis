package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A296177 G.f. equals the logarithm of the e.g.f. of A296176.
 * @author Gregory Morse
 */
public class A296177 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A296177() {
    super(n -> n.pow(5).negate(), (n, k) -> Z.NEG_ONE);
  }
}
