package irvine.math.partition;

import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.a001.A001055;
import junit.framework.TestCase;

/**
 * Tests for full factorization predicates.
 * @author Gregory Morse
 */
public class FactorizationProfileTest extends TestCase {

  public void testAverages() {
    final A001055 all = new A001055();
    for (int n = 2; n <= 200; ++n) {
      final Z value = Z.valueOf(n);
      assertEquals(all.a(n), FactorizationProfile.count(value, Kind.MEAN_EQUALS_MEDIAN)
        .add(FactorizationProfile.count(value, Kind.MEAN_DIFFERS_FROM_MEDIAN)));
    }
  }

  public void testOddLeastFactor() {
    for (int n = 1; n <= 400; ++n) {
      final Z value = Z.valueOf(n);
      assertEquals(!FactorizationProfile.count(value, Kind.ODD_MINIMUM).isZero(), FactorizationProfile.hasOddLeastFactor(value));
    }
  }
}
