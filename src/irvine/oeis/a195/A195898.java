package irvine.oeis.a195;

import irvine.oeis.a115.A115040;

/**
 * A195898 Smallest possible largest number in a set of n integers such that the sum of any two numbers is a positive cube.
 * @author Georg Fischer
 */
public class A195898 extends A115040 {

  /** Construct the sequence. */
  public A195898() {
    // As in the examples, allow negative members and include zero among the cubes.
    super(3, false);
  }
}
