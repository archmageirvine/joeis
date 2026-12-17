package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A230218 G.f. A(x) satisfies: [x^n] A(x)^(n^2+n+1) = 0 for n&gt;1.
 * @author Gregory Morse
 */
public class A230218 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A230218() {
    super(false, 1, n -> n.square().add(n).add(1), n -> Z.ZERO, n -> Z.ZERO);
  }
}
