package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.a010.A010106;

/**
 * A030121 Spontaneous magnetization coefficients for square lattice spin 5/2 Ising model.
 * @author Gregory Morse
 */
public class A030121 extends A010106 {

  private boolean mFirst = true;

  @Override
  public Z next() {
    final Z term = super.next();
    if (mFirst) {
      // Here the constant 5/2 is rounded up, whereas A010106 rounds down.
      mFirst = false;
      return term.add(1);
    }
    return term;
  }
}
