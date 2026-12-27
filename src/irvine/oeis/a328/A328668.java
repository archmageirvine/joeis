package irvine.oeis.a328;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A328668 Numbers whose binary expansion, without the most significant digit, is a necklace.
 * @author Gregory Morse
 */
public class A328668 extends FilterSequence {

  protected A328668(final int offset, final boolean coLyndon) {
    super(offset, new A001477(), n -> {
      final String s = n.toString(2).substring(1);
      for (int k = 1; k < s.length(); ++k) {
        final int cmp = s.compareTo(s.substring(k) + s.substring(0, k));
        if (coLyndon ? cmp <= 0 : cmp > 0) {
          return false;
        }
      }
      return !coLyndon || !s.isEmpty();
    });
  }

  /** Construct the sequence. */
  public A328668() {
    this(0, false);
  }
}
