package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a326.A326750;

/**
 * A329627 Smallest BII-number of a clutter (connected antichain) with n edges.
 * @author Gregory Morse
 */
public class A329627 extends Sequence0 {

  private final A326750 mSystems = new A326750();
  private int mN = -1;

  @Override
  public Z next() {
    // Removing a leaf of a spanning tree of the edge intersection
    // graph preserves connectedness. The minima increase with size.
    ++mN;
    Z code;
    do {
      code = mSystems.next();
    } while (code.bitCount() != mN);
    return code;
  }
}
