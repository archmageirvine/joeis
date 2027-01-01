package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A123666 Numbers with an even number of prime factors, at least half of which are 2.
 * @author Gregory Morse
 */
public class A123666 extends FilterSequence {

  /** Construct the sequence. */
  public A123666() {
    super(1, new A000027(), n -> {
      final int k = Functions.BIG_OMEGA.i(n);
      return (k & 1) == 0 && n.getLowestSetBit() >= k / 2;
    });
  }
}
