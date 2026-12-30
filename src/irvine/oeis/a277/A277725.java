package irvine.oeis.a277;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a158.A158919;

/**
 * A277725 Intersection of A158919 and A277723.
 * @author Gregory Morse
 */
public class A277725 extends IntersectionSequence {

  /** Construct the sequence. */
  public A277725() {
    super(1, new A158919(), new A277723());
  }
}
