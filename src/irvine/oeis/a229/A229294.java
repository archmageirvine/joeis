package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A229294 Number of solutions to x^2 + y^2 + z^2 + t^2 == n (mod 2*n) for x,y,z,t in [0, 2*n).
 * @author Gregory Morse
 */
public class A229294 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A229294() {
    super(1, (p, e) -> is2(p) ? Z.THREE.shiftLeft(2L * e)
      : p.pow(2L * e - 1).multiply(p.pow(e + 1).add(p.pow(e)).subtract(1)));
  }

  @Override
  public Z a(final Z n) {
    return super.a(n).shiftLeft(3);
  }
}
