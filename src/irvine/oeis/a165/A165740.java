package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.a159.A159257;

/**
 * A165740 Positive integers n such that solution to the toric n X n "Lights Out" puzzle is not unique (up to the order of flippings; each flipping appears at most once).
 * @author Sean A. Irvine
 */
public class A165740 extends A159257 {

  // Cf. http://www.win.tue.nl/~aeb/preprints/madaart2c.pdf
  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (deficiency(true) != 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
