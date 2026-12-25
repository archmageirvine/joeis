package irvine.oeis.a354;

import irvine.oeis.a091.A091077;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354886 Numbers that are palindromes in both ternary and balanced ternary representations with representations that are different.
 * @author Gregory Morse
 */
public class A354886 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354886() {
    super(1, new A091077(), v -> v.divide(4));
  }
}
