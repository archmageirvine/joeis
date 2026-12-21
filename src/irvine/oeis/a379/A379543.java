package irvine.oeis.a379;

import irvine.oeis.InverseSequence;

/**
 * A379543 Least number x such that there are exactly n multisets of positive integers &gt; 1 with sum + product = x. Position of first appearance of n in A379669.
 * @author Gregory Morse
 */
public class A379543 extends InverseSequence {

  /** Construct the sequence. */
  public A379543() {
    super(0, 0, new A379669().skip(1), 1);
  }
}
