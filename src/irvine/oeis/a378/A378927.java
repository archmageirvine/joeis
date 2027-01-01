package irvine.oeis.a378;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A378927 Positive numbers whose squares have at most three digits less than 9.
 * @author Gregory Morse
 */
public class A378927 extends FilterSequence {

  /** Construct the sequence. */
  public A378927() {
    super(1, new A000027(), k -> k.square().toString().chars().filter(d -> d < '9').count() <= 3);
  }
}
