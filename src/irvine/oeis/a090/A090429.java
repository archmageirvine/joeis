package irvine.oeis.a090;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A090429 3-digit numbers that do not resolve to 495 under the Kaprekar routine.
 * @author Georg Fischer
 */
public class A090429 extends FiniteSequence {

  /** Construct the sequence. */
  public A090429() {
    super(1, FINITE, IntStream.range(100, 1000).filter(n -> {
      int k = n;
      while (k >= 100 && k != 495) {
        k = Functions.KAPREKAR.i(k);
      }
      return k < 100;
    }).toArray());
  }
}
