package irvine.oeis.a246;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a113.A113963;

/**
 * A246704 Fixed points of permutations A113963, A246433.
 * @author Gregory Morse
 */
public class A246704 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A246704() {
    super(new A113963());
  }
}
