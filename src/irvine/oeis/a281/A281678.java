package irvine.oeis.a281;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A281678 Numbers k that have no digits in common with k^7.
 * @author Gregory Morse
 */
public class A281678 extends FilterSequence {

  /** Construct the sequence. */
  public A281678() {
    super(1, new A000027(), k -> {
      final String s = k.toString();
      return k.pow(7).toString().chars().noneMatch(d -> s.indexOf(d) >= 0);
    });
  }
}
