package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.a057.A057007;
import irvine.oeis.a160.A160449;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * A112615 Related to enumeration of branched orientable surface coverings over a non-orientable surface.
 * @author Georg Fischer
 */
public class A112615 extends A112613 {

  /** Construct the sequence. */
  public A112615() {
    // The balanced double cover has Betti number 2*4-1 = 7.
    super(new A057007(), new InverseEulerTransform(1, new A160449(1) {
      private int mN = 0;

      @Override
      public Z next() {
        return t(++mN, 7);
      }
    }));
  }
}
