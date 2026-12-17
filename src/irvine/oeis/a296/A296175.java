package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A296175 G.f. equals the logarithm of the e.g.f. of A296174.
 * @author Gregory Morse
 */
public class A296175 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A296175() {
    super(n -> n.pow(4).negate(), (n, k) -> Z.NEG_ONE);
  }
}
