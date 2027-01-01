package irvine.oeis.a343;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A343727 Numbers with all digits odd whose squares have only one odd digit.
 * @author Gregory Morse
 */
public class A343727 extends FilterSequence {

  /** Construct the sequence. */
  public A343727() {
    super(1, new A000027(), k -> k.toString().chars().allMatch(d -> (d & 1) != 0) && k.square().divide(10).toString().chars().allMatch(d -> (d & 1) == 0));
  }
}
