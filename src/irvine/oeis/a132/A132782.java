package irvine.oeis.a132;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A132782 Numbers with at least one occurrence of '1010' in binary representation.
 * @author Gregory Morse
 */
public class A132782 extends FilterSequence {

  /** Construct the sequence. */
  public A132782() {
    super(1, new A001477(), k -> k.toString(2).contains("1010"));
  }
}
