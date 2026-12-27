package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A350217 a(1) = 1; a(n) &gt; a(n-1) is the smallest number whose name in English does not contain the first letter of the name of a(n-1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A350217 extends FiniteSequence {

  /** Construct the sequence. */
  public A350217() {
    super(1, FINITE, 1);
    // One million starts with o and all larger numbers contain o.
    for (int k = 1; k < 1000000; ) {
      final char avoid = English.SINGLETON.toRawText(k).charAt(0);
      do {
        ++k;
      } while (English.SINGLETON.toRawText(k).indexOf(avoid) >= 0);
      add(Z.valueOf(k));
    }
  }
}
