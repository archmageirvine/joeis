package irvine.oeis.a392;

import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000040;

/**
 * A392371 Numbers k such that if the least prime index of k is x, then all subsequent prime indices are 2x.
 * @author Gregory Morse
 */
public class A392371 extends UnionSequence {

  /** Construct the sequence. */
  public A392371() {
    super(1, new A000040(), new A392700());
  }
}
