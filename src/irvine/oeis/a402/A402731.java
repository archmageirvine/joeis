package irvine.oeis.a402;

import irvine.oeis.InverseSequence;
import irvine.oeis.a403.A403867;

/**
 * A403557 Starting with 1, repeatedly insert, from left to right, the least unused positive integer between each pair of adjacent terms and after the last term, such that it is coprime to and differs by more than 1 from each neighbor. The sequence lists the numbers in their order of introduction.
 * @author Sean A. Irvine
 */
public class A402731 extends InverseSequence {

  /** Construct the sequence. */
  public A402731() {
    super(1, new A403867());
  }
}
