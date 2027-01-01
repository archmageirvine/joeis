package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A092629 Numbers that have a nonprime number of prime digits.
 * @author Gregory Morse
 */
public class A092629 extends FilterSequence {

  /** Construct the sequence. */
  public A092629() {
    super(1, new A000027(), k -> {
      final int[] c = ZUtils.digitCounts(k);
      return !Z.valueOf(c[2] + c[3] + c[5] + c[7]).isProbablePrime();
    });
  }
}
