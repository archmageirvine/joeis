package irvine.oeis.a277;

import irvine.oeis.IntersectionSequence;

/**
 * A277726 Intersection of A277722 and A277723.
 * @author Gregory Morse
 */
public class A277726 extends IntersectionSequence {

  /** Construct the sequence. */
  public A277726() {
    super(1, new A277722(), new A277723());
  }
}
