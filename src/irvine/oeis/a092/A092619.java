package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A092619 Numbers with property that number of prime digits is prime.
 * @author Gregory Morse
 */
public class A092619 extends FilterSequence {

  /** Construct the sequence. */
  public A092619() {
    super(1, new A000027(), k -> {
      final int[] c = ZUtils.digitCounts(k);
      return Z.valueOf(c[2] + c[3] + c[5] + c[7]).isProbablePrime();
    });
  }
}
