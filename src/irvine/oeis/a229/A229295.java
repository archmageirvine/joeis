package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A229295 Number of solutions to x^2 + y^2 + z^2 == n (mod 2n) for x,y,z in [0, 2*n).
 * @author Gregory Morse
 */
public class A229295 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A229295() {
    super(1, (p, e) -> is2(p) ? ((e & 1) == 1 ? Z.SIX : Z.ONE).shiftLeft(3L * (e / 2))
      : p.pow(e + (e - 1) / 2).multiply(p.pow(e / 2).multiply(p.add(1)).subtract(1)));
  }

  @Override
  public Z a(final Z n) {
    return super.a(n).shiftLeft(2);
  }
}
