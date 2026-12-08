package irvine.oeis.a354;

import irvine.oeis.FilterSequence;

/**
 * A354680 Terms of A354169 that are not powers of 2, in order of appearance.
 * @author Gregory Morse
 */
public class A354680 extends FilterSequence {

  /** Construct the sequence. */
  public A354680() {
    super(1, new A354169(), k -> k.bitCount() != 1);
  }
}
