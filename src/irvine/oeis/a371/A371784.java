package irvine.oeis.a371;

import irvine.oeis.FilterPositionSequence;

/**
 * A371784 Numbers with quanimous binary indices. Numbers whose binary indices can be partitioned in more than one way into blocks with the same sum.
 * @author Gregory Morse
 */
public class A371784 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A371784() {
    super(1, 1, new A371735().skip(), v -> v.intValueExact() > 1);
  }
}
