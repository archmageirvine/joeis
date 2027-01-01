package irvine.oeis.a338;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001006;

/**
 * A338220 Numbers k such that the Motzkin number A001006(k) is divisible by 5.
 * @author Gregory Morse
 */
public class A338220 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338220() {
    super(1, 0, new A001006(), n -> n.mod(5) == 0);
  }
}
