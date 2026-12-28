package irvine.oeis.a087;

import irvine.oeis.InverseSequence;

/**
 * A087975 a(n) is the smallest number having n as the largest number of distinct prime factors of any term in its 3x+1 trajectory.
 * @author Sean A. Irvine
 */
public class A087975 extends InverseSequence {

  /** Construct the sequence. */
  public A087975() {
    super(0, 0, new A087974());
  }
}
