package irvine.oeis.a231;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A231170 Semiprimes with equal number of even and odd digits.
 * @author Gregory Morse
 */
public class A231170 extends FilterSequence {

  /** Construct the sequence. */
  public A231170() {
    super(1, new A001358(), n -> {
      final String s = n.toString();
      return 2 * s.chars().filter(c -> (c & 1) == 0).count() == s.length();
    });
  }
}
