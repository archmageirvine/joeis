package irvine.oeis.a255;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a013.A013917;
import irvine.oeis.a071.A071150;

/**
 * A255017 Intersection of A013917 and A071150.
 * @author Gregory Morse
 */
public class A255017 extends IntersectionSequence {

  /** Construct the sequence. */
  public A255017() {
    super(1, new A013917(), new A071150());
  }
}
