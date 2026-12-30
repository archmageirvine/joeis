package irvine.oeis.a351;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.a239.A239455;

/**
 * A351592 Number of Look-and-Say partitions (A239455) of n without distinct multiplicities, i.e., those that are not Wilf partitions (A098859).
 * @author Gregory Morse
 */
public class A351592 extends A239455 {

  private int mN = -1;

  private boolean repeated(final int[] p) {
    final BitSet seen = new BitSet();
    for (int i = 0; i < p.length; ) {
      final int start = i;
      final int d = p[i++];
      while (i < p.length && p[i] == d) {
        ++i;
      }
      if (seen.get(i - start)) {
        return true;
      }
      seen.set(i - start);
    }
    return false;
  }

  @Override
  public Z next() {
    return Z.valueOf(images(++mN).stream().filter(this::repeated).count());
  }
}
