package irvine.oeis.a403;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a098.A098551;

/**
 * A403597 Distance to travel to n through all smaller integers, 1,2,...,n-1, in the Yellowstone sequence (A098550): a(1)=1, a(n) = a(n-1) + abs(A098551(n)-A098551(n-1)).
 * @author Sean A. Irvine
 */
public class A403597 extends PartialSumSequence {

  /** Construct the sequence. */
  public A403597() {
    super(1, new DifferenceSequence(new A098551().prepend(0), true));
  }
}
