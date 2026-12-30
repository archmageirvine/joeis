package irvine.oeis.a368;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.a167.A167507;

/**
 * A368829 Numbers with the same number of zeros and letters O in their French name.
 * @author Gregory Morse
 */
public class A368829 extends FilterSequence {

  /** Construct the sequence. */
  public A368829() {
    super(1, new A001477(), k -> k.toString().chars().filter(c -> c == '0').count() == A167507.letters(k.intValueExact()).chars().filter(c -> c == 'o').count());
  }
}
