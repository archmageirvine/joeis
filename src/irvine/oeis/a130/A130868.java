package irvine.oeis.a130;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A130868 Numbers k such that the set of digits of k^2 is the same as the set of digits of (k+1)^2.
 * @author Gregory Morse
 */
public class A130868 extends FilterSequence {

  /** Construct the sequence. */
  public A130868() {
    super(1, new A000027(), k -> {
      final String s = k.square().toString();
      final String t = k.add(1).square().toString();
      return s.chars().allMatch(d -> t.indexOf(d) >= 0) && t.chars().allMatch(d -> s.indexOf(d) >= 0);
    });
  }
}
