package irvine.oeis.transform;

import irvine.math.function.Functions;
import irvine.oeis.Sequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a276.A276086;
import irvine.oeis.a278.A278220;
import irvine.oeis.a328.A328477;
import irvine.oeis.a331.A331280;
import junit.framework.TestCase;

public class SparseGrowthKeysTest extends TestCase {

  public void testPrimorialLabels() {
    final Sequence expected = new RestrictedGrowthTransformSequence(0,
      new SimpleTransformSequence(0, new A276086(), Functions.LPF::z),
      new SimpleTransformSequence(0, new A276086(), new A046523()::a));
    final Sequence seq = new A328477();
    for (int k = 0; k < 128; ++k) {
      assertEquals(expected.next(), seq.next());
    }
  }

  public void testGrayRuns() {
    final Sequence expected = new RestrictedGrowthTransformSequence(1, new A278220());
    final Sequence seq = new A331280();
    for (int k = 0; k < 80; ++k) {
      assertEquals(expected.next(), seq.next());
    }
  }
}
