package irvine.oeis.a333;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A333226
 * @author Gregory Morse
 */
public class A333226 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333226() {
    super(1, 1, p -> CompositionParts.lcm(p));
  }
}
