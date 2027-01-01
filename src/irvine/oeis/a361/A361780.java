package irvine.oeis.a361;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A361780 Numbers that have digits consisting only of line segments {1, 4, 7} or curved digits {0, 3, 6, 8, 9}.
 * @author Gregory Morse
 */
public class A361780 extends FilterSequence {

  /** Construct the sequence. */
  public A361780() {
    super(1, new A001477(), k -> k.toString().chars().noneMatch(d -> d == '2' || d == '5'));
  }
}
