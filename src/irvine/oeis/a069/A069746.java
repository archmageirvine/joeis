package irvine.oeis.a069;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A069746 Four-digit numbers that do not resolve to 6174 under the Kaprekar map (see A151949).
 * @author Georg Fischer
 */
public class A069746 extends FiniteSequence {

  /** Construct the sequence. */
  public A069746() {
    super(1, FINITE, IntStream.range(1000, 10000).filter(n -> {
      int k = n;
      while (k >= 1000 && k != 6174) {
        k = Functions.KAPREKAR.i(k);
      }
      return k < 1000;
    }).toArray());
  }
}
