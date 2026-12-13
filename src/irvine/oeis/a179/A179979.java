package irvine.oeis.a179;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a108.A108971;

/**
 * A179979 Fixed points of permutations A108971, A179977, and A179978.
 * @author Gregory Morse
 */
public class A179979 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A179979() {
    super(new A108971());
  }
}
