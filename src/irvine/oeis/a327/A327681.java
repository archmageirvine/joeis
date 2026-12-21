package irvine.oeis.a327;

import irvine.oeis.a309.A309973;
import irvine.oeis.triangle.CentralTermSequence;

/**
 * A327681 Number of colored integer partitions of 2n using all colors of an n-set such that parts i have distinct color patterns in arbitrary order and each pattern for a part i has i colors in (weakly) increasing order.
 * @author Gregory Morse
 */
public class A327681 extends CentralTermSequence {

  /** Construct the sequence. */
  public A327681() {
    super(0, new A309973());
  }
}
