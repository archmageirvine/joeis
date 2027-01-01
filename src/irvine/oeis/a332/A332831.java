package irvine.oeis.a332;

import java.util.Arrays;
import java.util.stream.IntStream;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A332831 Numbers whose unsorted prime signature is neither weakly increasing nor weakly decreasing.
 * @author Gregory Morse
 */
public class A332831 extends FilterSequence {

  /** Construct the sequence. */
  public A332831() {
    super(1, new A000027(), k -> {
      final FactorSequence fs = Jaguar.factor(k);
      final int[] e = Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).toArray();
      return IntStream.range(1, e.length).anyMatch(j -> e[j - 1] < e[j]) && IntStream.range(1, e.length).anyMatch(j -> e[j - 1] > e[j]);
    });
  }
}
