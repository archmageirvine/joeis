package irvine.oeis.a161;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a151.A151740;
import irvine.oeis.a151.A151741;

/**
 * A161689 Intersection of A151740 and A151741.
 * @author Gregory Morse
 */
public class A161689 extends IntersectionSequence {

  /** Construct the sequence. */
  public A161689() {
    super(1, new A151740(), new A151741());
  }
}
