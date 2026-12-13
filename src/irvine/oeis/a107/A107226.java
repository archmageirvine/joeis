package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A107226 Numbers having in their Zeckendorf representation as many odd as even terms.
 * @author Gregory Morse
 */
public class A107226 extends FilterSequence {

  /** Construct the sequence. */
  public A107226() {
    super(1, new A000027(), n -> {
      final Z word = Zeckendorf.encode(n);
      final int termCount = word.bitCount();
      final long even = Zeckendorf.indices(word).filter(k -> k % 3 == 0).count();
      return termCount == 2 * even;
    });
  }
}
