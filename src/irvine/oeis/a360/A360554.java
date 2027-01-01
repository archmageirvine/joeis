package irvine.oeis.a360;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A360554 Numbers &gt; 1 whose unordered prime signature has non-integer median.
 * @author Gregory Morse
 */
public class A360554 extends FilterSequence {

  /** Construct the sequence. */
  public A360554() {
    super(1, new A000027(), k -> {
      final FactorSequence fs = Jaguar.factor(k);
      final int[] e = Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).sorted().toArray();
      return e.length > 0 && ((e[(e.length - 1) / 2] + e[e.length / 2]) & 1) != 0;
    });
  }
}
