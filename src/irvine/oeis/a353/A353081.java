package irvine.oeis.a353;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A353081 Numbers whose squares have the first two digits the same as the next two digits.
 * @author Gregory Morse
 */
public class A353081 extends FilterSequence {

  /** Construct the sequence. */
  public A353081() {
    super(1, new A000027(), k -> {
      final String s = k.square().toString();
      return s.length() >= 4 && s.regionMatches(0, s, 2, 2);
    });
  }
}
