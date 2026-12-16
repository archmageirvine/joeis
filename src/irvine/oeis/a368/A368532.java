package irvine.oeis.a368;

import irvine.oeis.BinaryIndexSubsets;
import irvine.oeis.FilterSequence;
import irvine.oeis.a367.A367907;

/**
 * A368532 Minimal numbers whose binary indices of binary indices contradict a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368532 extends FilterSequence {

  /** Construct the sequence. */
  public A368532() {
    super(1, new A367907(), BinaryIndexSubsets::minimal);
  }
}
