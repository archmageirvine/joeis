package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A296173 G.f. equals the logarithm of the e.g.f. of A296172.
 * @author Gregory Morse
 */
public class A296173 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A296173() {
    super(n -> n.pow(3).negate(), (n, k) -> Z.NEG_ONE);
  }
}
